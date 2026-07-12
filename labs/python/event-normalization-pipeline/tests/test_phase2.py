import unittest

from normalizer import Normalizer


class Phase2Coercion(unittest.TestCase):
    def setUp(self):
        self.n = Normalizer()

    def test_numeric_id_becomes_string(self):
        self.assertEqual(
            "42",
            self.n.normalize({"id": 42, "type": "x", "timestamp": "2026-01-01T00:00:00Z"})["id"],
        )

    def test_type_is_lowercase_trimmed(self):
        self.assertEqual(
            "order",
            self.n.normalize({"id": "1", "type": " Order ", "timestamp": "2026-01-01T00:00:00Z"})[
                "type"
            ],
        )

    def test_offset_timestamp_becomes_utc(self):
        self.assertEqual(
            "2026-01-01T00:00:00+00:00",
            self.n.normalize({"id": "1", "type": "x", "timestamp": "2026-01-01T05:30:00+05:30"})[
                "timestamp"
            ],
        )

    def test_amount_becomes_minor_units(self):
        result = self.n.normalize(
            {"id": "1", "type": "x", "timestamp": "2026-01-01T00:00:00Z", "amount": "12.34"}
        )
        self.assertEqual(1234, result["amount_minor"])
