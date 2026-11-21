"""Transfer verified GHCR layers from the Actions runner over the deployment SSH connection."""
import json
import os
from pathlib import Path
import re
import shutil
import subprocess
import sys
import tempfile
import time
from concurrent.futures import ThreadPoolExecutor


def send_parts(ssh, service, revision, request, work):
    batch, piece = request["batch"], request["piece"]
    if not re.fullmatch("transfer-[a-z0-9_]{8}", batch) or piece != 1024**2:
        raise ValueError("无效的分片传输参数")
    tasks = []
    for digest, size in request["missing"].items():
        path = Path(work) / digest[7:]
        if size != path.stat().st_size:
            raise ValueError("请求的镜像层与 GHCR 大小不符")
        tasks.extend((digest, offset) for offset in range(0, size, piece))

    def send_piece(task):
        digest, offset = task
        with (Path(work) / digest[7:]).open("rb") as source:
            source.seek(offset)
            data = source.read(piece)
        command = f'{os.environ["GITHUB_RUN_NUMBER"]} {revision} part {service} {batch} {digest} {offset // piece}'
        for attempt in range(4):
            if subprocess.run([*ssh, command], input=data).returncode == 0:
                return
            time.sleep(2**attempt)
        raise RuntimeError("分片传输多次失败")

    with ThreadPoolExecutor(max_workers=24) as pool:
        for _ in pool.map(send_piece, tasks):
            pass


def send(service, ssh):
    start = time.monotonic()
    revision = os.environ["GITHUB_SHA"]
    image = f"ghcr.io/kcmplus/kingcmaioa/{service}:{revision}"
    command = f'{os.environ["GITHUB_RUN_NUMBER"]} {revision} cache {service}'
    with subprocess.Popen([*ssh, command], stdin=subprocess.PIPE, stdout=subprocess.PIPE) as host:
        try:
            host.stdin.write(f'{os.environ["GITHUB_ACTOR"]}\n{os.environ["GHCR_TOKEN"]}\n'.encode())
            host.stdin.flush()
            request = json.loads(host.stdout.readline(32768))
            parallel = isinstance(request, dict)
            missing = list(request["missing"]) if parallel else request
            if not isinstance(missing, list) or len(missing) > 128 or any(
                    not isinstance(d, str) or not re.fullmatch("sha256:[0-9a-f]{64}", d) for d in missing):
                raise ValueError("服务器请求了无效的镜像层")
            transferred = 0
            if missing:
                with tempfile.TemporaryDirectory() as work:
                    subprocess.run(["skopeo", "copy", "--preserve-digests", "--src-authfile",
                                    str(Path(os.environ["DOCKER_CONFIG"]) / "config.json"),
                                    "docker://" + image, "dir:" + work], check=True)
                    if parallel:
                        send_parts(ssh, service, revision, request, work)
                        host.stdin.write(b"READY\n")
                    else:
                        for digest in missing:
                            with (Path(work) / digest[7:]).open("rb") as source:
                                shutil.copyfileobj(source, host.stdin, 1024**2)
                    transferred = sum((Path(work) / digest[7:]).stat().st_size for digest in missing)
        finally:
            host.stdin.close()
        if host.wait():
            raise RuntimeError(f"{service} 镜像缓存未通过服务器校验")
    result = (f"{service} 已传输 {len(missing)} 个缺少的镜像层，共 {transferred / 1024**2:.2f} MiB，"
              f"用时 {time.monotonic() - start:.0f} 秒")
    print(result, flush=True)
    with open(os.environ["GITHUB_STEP_SUMMARY"], "a", encoding="utf-8") as summary:
        print(result, file=summary)


if __name__ == "__main__":
    for name in ("gateway", "workflow", "backend", "preview"):
        send(name, sys.argv[1:])
