import importlib.util
import subprocess
import unittest
from email.message import Message
from contextlib import redirect_stderr, redirect_stdout
from io import BytesIO, StringIO
from pathlib import Path
from unittest.mock import patch


spec = importlib.util.spec_from_file_location(
    "check_local", Path(__file__).resolve().parents[1] / "tools" / "check-local.py"
)
checks = importlib.util.module_from_spec(spec)
spec.loader.exec_module(checks)


def response(content_type, body):
    stream = BytesIO(body)
    stream.headers = Message()
    stream.headers["Content-Type"] = content_type
    return stream


class AvailabilityTests(unittest.TestCase):
    def test_spa_fallback_is_not_javascript(self):
        pages = [response("text/html", b'<script src="/entry.js"></script>'),
                 response("text/html", b"<html></html>")]
        with patch.object(checks.HTTP, "open", side_effect=pages), self.assertRaises(ValueError):
            checks.frontend("http://127.0.0.1:18080/")

    def test_login_http_success_can_be_an_application_error(self):
        with patch.object(checks.HTTP, "open", return_value=response("application/json", b'{"code":500}')):
            with self.assertRaises(ValueError):
                checks.login("http://127.0.0.1:18080/")

    def test_login_checks_current_user_with_browser_language(self):
        replies = [response("application/json", b'{"code":200,"data":{"isTenant":false}}'),
                   response("application/json", b'{"code":600}')]
        with patch.object(checks.HTTP, "open", side_effect=replies) as opened:
            checks.login("http://127.0.0.1:18080/")
        request = opened.call_args.args[0]
        self.assertEqual("/api/oauth/CurrentUser?systemCode=&isBackend=0", request.selector)
        self.assertIn("zh-CN", request.get_header("Accept-language"))

    def test_login_fails_when_current_user_stalls(self):
        replies = [response("application/json", b'{"code":200,"data":{"isTenant":false}}'), TimeoutError()]
        with patch.object(checks.HTTP, "open", side_effect=replies), self.assertRaisesRegex(ValueError, "当前用户信息超时"):
            checks.login("http://127.0.0.1:18080/")

    def test_workflow_checks_the_result_even_when_transport_succeeds(self):
        with patch.object(checks, "compose", return_value='{"success":false,"code":500,"data":[]}'):
            with self.assertRaises(ValueError):
                checks.workflow()
        with patch.object(checks, "compose", return_value='{"success":true,"code":"200","data":[]}'):
            self.assertIn("0", checks.workflow())

    def test_missing_container_is_reported(self):
        with patch.object(checks, "compose", return_value="gateway|running|healthy"):
            with self.assertRaisesRegex(ValueError, "workflow"):
                checks.services()

    def test_workflow_timeout_is_reported(self):
        timeout = subprocess.CompletedProcess([], 28, "", "")
        with patch.object(checks.subprocess, "run", return_value=timeout):
            with self.assertRaisesRegex(ValueError, "接口请求超时"):
                checks.workflow()

    def test_command_fails_when_only_the_workflow_query_times_out(self):
        def command(*args):
            if args[0] == "ps":
                return "\n".join(f"{name}|running|healthy" for name in
                                 ("backend", "gateway", "mysql", "redis", "workflow"))
            if "mysql" in args:
                return "1"
            if "redis" in args:
                return "PONG"
            raise ValueError("接口请求超时")

        error = StringIO()
        with patch.object(checks, "COMPOSE", spec=Path) as compose_file, \
             patch.object(checks, "compose", side_effect=command), \
             patch.object(checks, "frontend", return_value="OK"), \
             patch.object(checks, "login", return_value="OK"), \
             redirect_stdout(StringIO()), redirect_stderr(error):
            compose_file.is_file.return_value = True
            self.assertEqual(1, checks.main())
        self.assertIn("[失败] 工作流：接口请求超时", error.getvalue())
