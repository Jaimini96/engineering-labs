import tempfile
import unittest
from pathlib import Path

from store import FileStore


class Phase2Persistence(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.path = Path(self.temp.name) / "data.log"

    def tearDown(self):
        self.temp.cleanup()

    def reopen(self):
        return FileStore(self.path)

    def test_put_survives_reopen(self):
        store = self.reopen()
        store.put("a", "1")
        self.assertEqual("1", self.reopen().get("a"))

    def test_overwrite_survives_reopen(self):
        store = self.reopen()
        store.put("a", "1")
        store.put("a", "2")
        self.assertEqual("2", self.reopen().get("a"))

    def test_delete_survives_reopen(self):
        store = self.reopen()
        store.put("a", "1")
        store.delete("a")
        self.assertIsNone(self.reopen().get("a"))

    def test_special_characters_round_trip(self):
        store = self.reopen()
        store.put("a\n✓", 'x\n"y')
        self.assertEqual('x\n"y', self.reopen().get("a\n✓"))
