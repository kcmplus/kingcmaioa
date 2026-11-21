#!/usr/bin/env python3
"""检查 kcg-local 的服务状态、浏览器入口和只读业务接口。"""
import json
import subprocess
import sys
from html.parser import HTMLParser
from pathlib import Path
from urllib.parse import urljoin, urlsplit
from urllib.request import HTTPRedirectHandler, ProxyHandler, Request, build_opener

COMPOSE = Path(__file__).resolve().parents[1] / "deploy-local" / "compose.yaml"


def compose(*args):
    result = subprocess.run(
        ["docker", "compose", "-f", str(COMPOSE), "--profile", "app", *args],
        capture_output=True, text=True, timeout=25,
    )
    if result.returncode == 28 and "curl" in args:
        raise ValueError("接口请求超时")
    if result.returncode:
        raise ValueError(f"Docker 命令失败（退出码 {result.returncode}）")
    return result.stdout.strip()


def require(condition, message):
    if not condition:
        raise ValueError(message)


def services():
    rows = compose("ps", "--all", "--format", "{{.Service}}|{{.State}}|{{.Health}}")
    states = {row[0]: row[1:] for row in (line.split("|") for line in rows.splitlines())}
    issues = []
    for name in ("backend", "gateway", "mysql", "redis", "workflow"):
        status = states.get(name, ["缺失"])
        if status != ["running", "healthy"]:
            issues.append(f"{name} {' '.join(status)}")
    require(not issues, "，".join(issues))
    return "5 个服务健康"


class NoRedirect(HTTPRedirectHandler):
    def redirect_request(self, *args):
        return None


HTTP = build_opener(ProxyHandler({}), NoRedirect())


class Assets(HTMLParser):
    def __init__(self):
        super().__init__()
        self.scripts = []
        self.styles = []

    def handle_starttag(self, tag, attrs):
        attrs = dict(attrs)
        if tag == "script" and attrs.get("src"):
            self.scripts.append(attrs["src"])
        if tag == "link" and "stylesheet" in (attrs.get("rel") or "").lower().split() and attrs.get("href"):
            self.styles.append(attrs["href"])


def frontend(base):
    with HTTP.open(base, timeout=10) as page:
        require(page.headers.get_content_type() == "text/html", "首页未返回 HTML")
        assets = Assets()
        assets.feed(page.read().decode("utf-8"))
    require(assets.scripts, "首页没有引用入口脚本")
    checked = 0
    for paths, types in [(assets.scripts, {"text/javascript", "application/javascript"}),
                         (assets.styles, {"text/css"})]:
        for path in dict.fromkeys(paths):
            url = urljoin(base, path)
            require(urlsplit(url)[:2] == urlsplit(base)[:2], f"入口资源指向外部地址：{path}")
            with HTTP.open(url, timeout=10) as response:
                require(response.headers.get_content_type() in types and response.read(1),
                        f"资源类型错误或为空：{path}")
            checked += 1
    return f"首页和 {checked} 个入口资源可访问"


def login(base):
    with HTTP.open(urljoin(base, "/api/oauth/getLoginConfig"), timeout=10) as response:
        result = json.load(response)
    require(isinstance(result, dict) and result.get("code") == 200
            and isinstance(result.get("data"), dict) and "isTenant" in result["data"],
            "登录配置接口未返回有效配置")
    # 浏览器首次加载还会解析语言头并读取当前会话。用匿名请求走这条路径。
    request = Request(urljoin(base, "/api/oauth/CurrentUser?systemCode=&isBackend=0"),
                      headers={"Accept-Language": "zh-CN,zh;q=0.9"})
    try:
        with HTTP.open(request, timeout=10) as response:
            session = json.load(response)
    except TimeoutError as exc:
        raise ValueError("读取当前用户信息超时") from exc
    require(isinstance(session, dict) and session.get("code") == 600,
            "当前用户接口未返回预期的未登录状态")
    return "登录配置和当前用户接口均已响应"


def mysql():
    value = compose("exec", "-T", "mysql", "sh", "-c",
                    'MYSQL_PWD="$MYSQL_ROOT_PASSWORD" mysql --connect-timeout=5 -N -uroot -e "SELECT 1"')
    require(value == "1", "MySQL 查询结果异常")
    return "只读查询成功"


def redis():
    value = compose("exec", "-T", "redis", "sh", "-c",
                    'REDISCLI_AUTH="$REDIS_PASSWORD" redis-cli ping')
    require(value == "PONG", "Redis 未返回 PONG")
    return "已收到 PONG"


def workflow():
    raw = compose("exec", "-T", "workflow", "curl", "-fsS", "--max-time", "15",
                  "http://127.0.0.1:31000/api/Flow/definition/list")
    result = json.loads(raw)
    require(isinstance(result, dict) and result.get("success") is True
            and result.get("code") in ("200", 200) and isinstance(result.get("data"), list),
            "工作流未返回有效的流程定义列表")
    return f"查询成功，共 {len(result['data'])} 个流程定义"


def main():
    if not COMPOSE.is_file():
        print("未找到 deploy-local/compose.yaml，请在已配置 kcg-local 的机器上运行。", file=sys.stderr)
        return 1
    base = "http://127.0.0.1:18080/"
    checks = [("容器", services), ("页面", lambda: frontend(base)),
              ("登录入口", lambda: login(base)), ("MySQL", mysql),
              ("Redis", redis), ("工作流", workflow)]
    failed = 0
    for name, check in checks:
        try:
            print(f"[通过] {name}：{check()}")
        except (OSError, ValueError, subprocess.TimeoutExpired) as exc:
            print(f"[失败] {name}：{exc}", file=sys.stderr)
            failed += 1
    return int(bool(failed))


if __name__ == "__main__":
    sys.exit(main())
