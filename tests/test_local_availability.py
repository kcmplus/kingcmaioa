import importlib.util
import unittest
from email.message import Message
from io import BytesIO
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
