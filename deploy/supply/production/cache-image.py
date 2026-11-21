"""Receive only missing blobs. The image name and manifest come from GHCR on the host."""
import hashlib
import io
import json
import os
from pathlib import Path
import re
import subprocess
import sys
import tarfile
import tempfile
from contextlib import nullcontext


CACHE_ROOT = Path("/opt/kcm-supply")
PIECE_SIZE = 1024**2


class HashedReader:
    def __init__(self, stream):
        self.stream = stream
        self.hash = hashlib.sha256()

    def read(self, size):
        block = self.stream.read(size)
        self.hash.update(block)
        return block


def add_entry(archive, name, size, stream):
    entry = tarfile.TarInfo(name)
    entry.size = size
    archive.addfile(entry, stream)


def receive_part(run, revision, service, batch, digest, index):
    if not re.fullmatch("transfer-[a-z0-9_]{8}", batch) or not re.fullmatch("sha256:[a-f0-9]{64}", digest):
        raise ValueError("无效的分片")
    directory = CACHE_ROOT / batch
    state = json.loads((directory / "allowed.json").read_text())
    if [run, revision, service] != state["release"]:
        raise ValueError("分片与发布任务不符")
    offset = int(index) * PIECE_SIZE
    size = state["blobs"][digest]
    if not 0 <= offset < size:
        raise ValueError("分片超出范围")
    length = min(PIECE_SIZE, size - offset)
    data = sys.stdin.buffer.read(length + 1)
    if len(data) != length:
        raise ValueError("分片大小错误")
    with (directory / digest[7:]).open("r+b") as target:
        target.seek(offset)
        target.write(data)


def cache(service, revision, run=""):
    if service not in ("gateway", "backend", "workflow", "preview") or not re.fullmatch("[0-9a-f]{40}", revision):
        raise ValueError("无效的服务或版本")
    image = f"ghcr.io/kcmplus/kingcmaioa/{service}:{revision}"
    raw = subprocess.check_output(["skopeo", "inspect", "--raw", "--authfile",
                                   str(Path(os.environ["DOCKER_CONFIG"]) / "config.json"), "docker://" + image])
    manifest = json.loads(raw)
    if manifest["mediaType"] not in ("application/vnd.docker.distribution.manifest.v2+json",
                                     "application/vnd.oci.image.manifest.v1+json"):
        raise ValueError("需要单一平台的镜像")
    blobs = {}
    for item in [manifest["config"], *manifest["layers"]]:
        digest, size = item["digest"], item["size"]
        if not re.fullmatch("sha256:[0-9a-f]{64}", digest) or not isinstance(size, int) or size <= 0:
            raise ValueError("镜像清单中有无效的层")
        blobs[digest] = size
    if len(blobs) > 128 or sum(blobs.values()) > 3 * 1024**3:
        raise ValueError("镜像超过本机缓存容量")

    ctr = ["ctr", "--namespace", "moby", "content"]
    present = set(subprocess.check_output([*ctr, "ls", "-q"], text=True).splitlines())
    missing = [digest for digest in blobs if digest not in present]
    if not missing:
        print("[]", flush=True)
        return
    manifest_hash = hashlib.sha256(raw).hexdigest()
    index = {"schemaVersion": 2, "manifests": [{
        "mediaType": manifest["mediaType"], "size": len(raw), "digest": "sha256:" + manifest_hash,
        "annotations": {"io.containerd.image.name": image, "org.opencontainers.image.ref.name": image},
    }]}
    with tempfile.TemporaryDirectory(prefix="transfer-", dir=CACHE_ROOT) as work:
        parallel = sum(blobs[d] for d in missing) >= 4 * PIECE_SIZE
        if parallel:
            sizes = {d: blobs[d] for d in missing}
            for digest, size in sizes.items():
                with (Path(work) / digest[7:]).open("xb") as part:
                    part.truncate(size)
            (Path(work) / "allowed.json").write_text(json.dumps({"release": [run, revision, service], "blobs": sizes}))
            print(json.dumps({"batch": Path(work).name, "missing": sizes, "piece": PIECE_SIZE}), flush=True)
            if sys.stdin.buffer.readline(16) != b"READY\n":
                raise ValueError("分片传输未完成")
        else:
            print(json.dumps(missing), flush=True)
        path = Path(work) / "image.tar"
        with tarfile.open(path, "w", copybufsize=1024**2) as archive:
            for name, value in [("oci-layout", b'{"imageLayoutVersion":"1.0.0"}'),
                                ("index.json", json.dumps(index).encode()), ("blobs/sha256/" + manifest_hash, raw)]:
                add_entry(archive, name, len(value), io.BytesIO(value))
            for digest, size in blobs.items():
                name = "blobs/sha256/" + digest[7:]
                if digest in present:
                    with subprocess.Popen([*ctr, "get", digest], stdout=subprocess.PIPE) as local:
                        add_entry(archive, name, size, local.stdout)
                        if local.wait():
                            raise RuntimeError("本机镜像层读取失败")
                else:
                    source = (Path(work) / digest[7:]).open("rb") if parallel else nullcontext(sys.stdin.buffer)
                    with source as incoming:
                        reader = HashedReader(incoming)
                        add_entry(archive, name, size, reader)
                        if reader.hash.hexdigest() != digest[7:]:
                            raise ValueError("传输内容与 GHCR 的摘要不一致")
        subprocess.run(["docker", "image", "load", "-i", str(path)], check=True, stdout=sys.stderr)


if __name__ == "__main__":
    if sys.argv[1] == "part":
        receive_part(*sys.argv[2:])
    else:
        cache(*sys.argv[1:])
