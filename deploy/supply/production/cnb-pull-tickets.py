"""Resolve the four published images and stream digest-scoped requests to SSH."""
import base64
import json
import os
import re
import sys
from urllib.parse import urlencode
from urllib.request import Request, urlopen

REGISTRY = "https://docker.cnb.cool"
ACCEPT = ", ".join((
    "application/vnd.oci.image.index.v1+json",
    "application/vnd.docker.distribution.manifest.list.v2+json",
    "application/vnd.oci.image.manifest.v1+json",
    "application/vnd.docker.distribution.manifest.v2+json",
))


def pull_ticket(service, tag, revision, basic):
    path = f"kcm2026/kingcmaioa/{service}"
    query = urlencode({"service": "cnb-registry", "scope": f"repository:{path}:pull"})
    request = Request(f"{REGISTRY}/service/token?{query}", headers={"Authorization": basic})
    with urlopen(request, timeout=30) as response:
        token = json.load(response)["token"]
    if not re.fullmatch(r"[A-Za-z0-9._~+/=-]+", token):
        raise ValueError("Invalid registry ticket")
    digests = []
    for ref in (tag, revision):
        request = Request(f"{REGISTRY}/v2/{path}/manifests/{ref}", method="HEAD",
                          headers={"Authorization": f"Bearer {token}", "Accept": ACCEPT})
        with urlopen(request, timeout=30) as response:
            digests.append(response.headers.get("Docker-Content-Digest", ""))
    if digests[0] != digests[1] or not re.fullmatch(r"sha256:[0-9a-f]{64}", digests[0]):
        raise ValueError(f"{service}: Tag 和提交号的镜像摘要不一致")
    return f"{service} {digests[0]} {token}"


if __name__ == "__main__":
    if sys.stdout.isatty():
        sys.exit("拉取票据必须直接传给 SSH")
    user = os.environ["CNB_TOKEN_USER_NAME"]
    secret = os.environ["CNB_TOKEN"]
    basic = "Basic " + base64.b64encode(f"{user}:{secret}".encode()).decode()
    lines = [pull_ticket(service, *sys.argv[1:], basic)
             for service in ("gateway", "backend", "workflow", "preview")]
    print("\n".join(lines))
