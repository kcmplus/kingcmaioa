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


CACHE_ROOT = Path("/opt/kcm-supply")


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


def cache(service, revision):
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
    print(json.dumps(missing), flush=True)
    if not missing:
        return
    manifest_hash = hashlib.sha256(raw).hexdigest()
    index = {"schemaVersion": 2, "manifests": [{
        "mediaType": manifest["mediaType"], "size": len(raw), "digest": "sha256:" + manifest_hash,
        "annotations": {"io.containerd.image.name": image, "org.opencontainers.image.ref.name": image},
    }]}
    with tempfile.TemporaryDirectory(dir=CACHE_ROOT) as work:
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
                    reader = HashedReader(sys.stdin.buffer)
                    add_entry(archive, name, size, reader)
                    if reader.hash.hexdigest() != digest[7:]:
                        raise ValueError("传输内容与 GHCR 的摘要不一致")
        subprocess.run(["docker", "image", "load", "-i", str(path)], check=True, stdout=sys.stderr)


if __name__ == "__main__":
    cache(*sys.argv[1:])
