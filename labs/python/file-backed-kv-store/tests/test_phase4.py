import tempfile
import unittest
from pathlib import Path

from store import FileStore


class Phase4Compaction(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.path = Path(self.temp.name) / "data.log"

    def tearDown(self):
        self.temp.cleanup()

    def test_compaction_preserves_live_values(self):
        store = FileStore(self.path)
        store.put("a", "1")
        store.put("b", "2")
        store.compact()
        reopened = FileStore(self.path)
        self.assertEqual("1", reopened.get("a"))
        self.assertEqual("2", reopened.get("b"))

    def test_compaction_drops_history(self):
        store = FileStore(self.path)
        [store.put("a", str(i)) for i in range(20)]
        before = self.path.stat().st_size
        store.compact()
        self.assertLess(self.path.stat().st_size, before)

    def test_deleted_keys_do_not_reappear(self):
        store = FileStore(self.path)
        store.put("a", "1")
        store.delete("a")
        store.compact()
        self.assertIsNone(FileStore(self.path).get("a"))

    def test_store_remains_writable_after_compaction(self):
        store = FileStore(self.path)
        store.put("a", "1")
        store.compact()
        store.put("b", "2")
        self.assertEqual("2", FileStore(self.path).get("b"))
