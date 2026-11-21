"""Transfer verified GHCR layers from the Actions runner over the deployment SSH connection."""
import json
import os
from pathlib import Path
import re
import shutil
import subprocess
import sys
import tempfile


def send(service, ssh):
    revision = os.environ["GITHUB_SHA"]
    image = f"ghcr.io/kcmplus/kingcmaioa/{service}:{revision}"
    command = f'{os.environ["GITHUB_RUN_NUMBER"]} {revision} cache {service}'
    with subprocess.Popen([*ssh, command], stdin=subprocess.PIPE, stdout=subprocess.PIPE) as host:
        try:
            host.stdin.write(f'{os.environ["GITHUB_ACTOR"]}\n{os.environ["GHCR_TOKEN"]}\n'.encode())
            host.stdin.flush()
            missing = json.loads(host.stdout.readline(16384))
            if not isinstance(missing, list) or len(missing) > 128 or any(
                    not isinstance(d, str) or not re.fullmatch("sha256:[0-9a-f]{64}", d) for d in missing):
                raise ValueError("服务器请求了无效的镜像层")
            transferred = 0
            if missing:
                with tempfile.TemporaryDirectory() as work:
                    subprocess.run(["skopeo", "copy", "--preserve-digests", "--src-authfile",
                                    str(Path(os.environ["DOCKER_CONFIG"]) / "config.json"),
                                    "docker://" + image, "dir:" + work], check=True)
                    for digest in missing:
                        blob = Path(work) / digest[7:]
                        with blob.open("rb") as source:
                            shutil.copyfileobj(source, host.stdin, 1024**2)
                        transferred += blob.stat().st_size
        finally:
            host.stdin.close()
        if host.wait():
            raise RuntimeError(f"{service} 镜像缓存未通过服务器校验")
    result = f"{service} 已传输 {len(missing)} 个缺少的镜像层，共 {transferred / 1024**2:.1f} MiB"
    print(result, flush=True)
    with open(os.environ["GITHUB_STEP_SUMMARY"], "a", encoding="utf-8") as summary:
        print(result, file=summary)


if __name__ == "__main__":
    for name in ("gateway", "workflow", "backend", "preview"):
        send(name, sys.argv[1:])
