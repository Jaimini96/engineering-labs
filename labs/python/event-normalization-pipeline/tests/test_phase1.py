import unittest

from normalizer import NormalizationError, Normalizer


class Phase1Canonical(unittest.TestCase):
    def setUp(self):
        self.n = Normalizer()
        self.base = {"id": "e1", "type": "order", "timestamp": "2026-01-01T00:00:00Z"}

    def test_canonical_fields(self):
        self.assertEqual(
            {
                "id": "e1",
                "type": "order",
                "timestamp": "2026-01-01T00:00:00+00:00",
                "attributes": {},
            },
            self.n.normalize(self.base),
        )

    def test_attributes_are_copied(self):
        event = {**self.base, "attributes": {"x": 1}}
        result = self.n.normalize(event)
        event["attributes"]["x"] = 2
        self.assertEqual(1, result["attributes"]["x"])

    def test_extra_top_level_fields_are_dropped(self):
        self.assertNotIn("extra", self.n.normalize({**self.base, "extra": 1}))

    def test_missing_required_field_fails(self):
        event = dict(self.base)
        del event["id"]
        self.assertRaises(NormalizationError, self.n.normalize, event)
