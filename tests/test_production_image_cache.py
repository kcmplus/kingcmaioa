import contextlib
import hashlib
import importlib.util
import io
import json
from pathlib import Path
import sys
import tarfile
import tempfile
import unittest
from unittest.mock import MagicMock, patch


script = Path(__file__).resolve().parents[1] / "deploy/supply/production/cache-image.py"
spec = importlib.util.spec_from_file_location("image_cache", script)
cache = importlib.util.module_from_spec(spec)
spec.loader.exec_module(cache)


def descriptor(content):
    return {"digest": "sha256:" + hashlib.sha256(content).hexdigest(), "size": len(content)}


class ImageCacheTests(unittest.TestCase):
    config = b"image config"
    layer = b"compressed layer"
    revision = "a" * 40

    def receive(self, incoming, existing, load):
        manifest = {"mediaType": "application/vnd.oci.image.manifest.v1+json",
                    "config": descriptor(self.config), "layers": [descriptor(self.layer)]}
        responses = [json.dumps(manifest).encode(), "\n".join(existing)]
        stdin = io.TextIOWrapper(io.BytesIO(incoming))
        output = io.StringIO()
        with tempfile.TemporaryDirectory() as work, contextlib.ExitStack() as stack:
            stack.enter_context(patch.object(cache, "CACHE_ROOT", Path(work)))
            stack.enter_context(patch.dict(cache.os.environ, {"DOCKER_CONFIG": work}))
            stack.enter_context(patch.object(sys, "stdin", stdin))
            stack.enter_context(contextlib.redirect_stdout(output))
            stack.enter_context(patch.object(cache.subprocess, "check_output", side_effect=responses))
            stack.enter_context(patch.object(cache.subprocess, "run", side_effect=load))
            cache.cache("gateway", self.revision)
        return json.loads(output.getvalue())

    def test_imports_only_the_expected_image_and_verified_layers(self):
        loaded = []

        def load(args, **kwargs):
            self.assertEqual(args[:4], ["docker", "image", "load", "-i"])
            with tarfile.open(args[4]) as tar:
                index = json.load(tar.extractfile("index.json"))
                loaded.append(index["manifests"][0]["annotations"]["io.containerd.image.name"])
                for data in (self.config, self.layer):
                    path = descriptor(data)["digest"].replace(":", "/")
                    self.assertEqual(tar.extractfile("blobs/" + path).read(), data)

        missing = self.receive(self.config + self.layer, [], load)
        self.assertEqual(missing, [descriptor(d)["digest"] for d in (self.config, self.layer)])
        self.assertEqual(loaded, ["ghcr.io/kcmplus/kingcmaioa/gateway:" + self.revision])

    def test_rejects_corruption_before_import(self):
        with self.assertRaisesRegex(ValueError, "摘要"):
            self.receive(self.config + b"x" * len(self.layer), [], self.fail)

    def test_cached_image_requires_no_transfer(self):
        digests = [descriptor(d)["digest"] for d in (self.config, self.layer)]
        self.assertEqual(self.receive(b"", digests, self.fail), [])

    def test_cached_layer_is_read_locally(self):
        process = MagicMock()
        local = process.return_value.__enter__.return_value
        local.stdout = io.BytesIO(self.config)
        local.wait.return_value = 0
        config_digest = descriptor(self.config)["digest"]
        with patch.object(cache.subprocess, "Popen", process):
            requested = self.receive(self.layer, [config_digest], lambda *args, **kwargs: None)
        self.assertEqual(requested, [descriptor(self.layer)["digest"]])
        self.assertEqual(process.call_args.args[0][-2:], ["get", config_digest])

    def test_out_of_order_parts_reconstruct_only_the_authorized_blob(self):
        content = b"a" * cache.PIECE_SIZE + b"tail"
        digest = descriptor(content)["digest"]
        with tempfile.TemporaryDirectory() as root, patch.object(cache, "CACHE_ROOT", Path(root)):
            stage = Path(root) / "transfer-abcd1234"
            stage.mkdir()
            (stage / "allowed.json").write_text(json.dumps({
                "release": ["17", self.revision, "gateway"], "blobs": {digest: len(content)}}))
            target = stage / digest[7:]
            target.touch()
            args = ["17", self.revision, "gateway", stage.name, digest]
            for index, data in [(1, b"tail"), (0, content[:-4])]:
                with patch.object(sys, "stdin", io.TextIOWrapper(io.BytesIO(data))):
                    cache.receive_part(*args, str(index))
            self.assertEqual(target.read_bytes(), content)
            with self.assertRaises(ValueError):
                cache.receive_part("18", *args[1:], "0")
            with self.assertRaises(ValueError):
                cache.receive_part(*args, "2")
