import json
import tempfile
import unittest
from pathlib import Path

from store import CorruptLogError, FileStore


class Phase3Recovery(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.path = Path(self.temp.name) / "data.log"

    def tearDown(self):
        self.temp.cleanup()

    def test_incomplete_final_record_is_ignored(self):
        self.path.write_text('{"op":"put","key":"a","value":"1"}\n{"op":')
        self.assertEqual("1", FileStore(self.path).get("a"))

    def test_invalid_committed_record_is_rejected(self):
        self.path.write_text("not-json\n")
        self.assertRaises(CorruptLogError, FileStore, self.path)

    def test_unknown_operation_is_rejected(self):
        self.path.write_text(json.dumps({"op": "wat", "key": "a"}) + "\n")
        self.assertRaises(CorruptLogError, FileStore, self.path)

    def test_recovery_applies_records_in_order(self):
        self.path.write_text(
            "\n".join(
                [
                    json.dumps({"op": "put", "key": "a", "value": "1"}),
                    json.dumps({"op": "delete", "key": "a"}),
                ]
            )
            + "\n"
        )
        self.assertIsNone(FileStore(self.path).get("a"))
