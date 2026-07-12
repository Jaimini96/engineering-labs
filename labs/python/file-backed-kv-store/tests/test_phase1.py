import tempfile
import unittest
from pathlib import Path

from store import FileStore


class Phase1Mapping(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.store = FileStore(Path(self.temp.name) / "data.log")

    def tearDown(self):
        self.temp.cleanup()

    def test_missing_key_returns_none(self):
        self.assertIsNone(self.store.get("missing"))

    def test_put_returns_current_value(self):
        self.store.put("a", "1")
        self.assertEqual("1", self.store.get("a"))

    def test_overwrite_replaces_value(self):
        self.store.put("a", "1")
        self.store.put("a", "2")
        self.assertEqual("2", self.store.get("a"))

    def test_delete_reports_presence(self):
        self.store.put("a", "1")
        self.assertTrue(self.store.delete("a"))
        self.assertFalse(self.store.delete("a"))

    def test_empty_key_is_rejected(self):
        with self.assertRaises(ValueError):
            self.store.put("", "value")
