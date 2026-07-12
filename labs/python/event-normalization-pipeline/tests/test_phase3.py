import unittest

from normalizer import NormalizationError, Normalizer


class Phase3Diagnostics(unittest.TestCase):
    def setUp(self):
        self.n = Normalizer()

    def issues(self, event):
        with self.assertRaises(NormalizationError) as caught:
            self.n.normalize(event)
        return caught.exception.issues

    def test_reports_all_missing_fields(self):
        self.assertEqual({"id", "type", "timestamp"}, {i.field for i in self.issues({})})

    def test_invalid_timestamp_is_identified(self):
        self.assertEqual(
            "timestamp", self.issues({"id": "1", "type": "x", "timestamp": "bad"})[0].field
        )

    def test_invalid_amount_is_identified(self):
        self.assertIn(
            "amount",
            {
                i.field
                for i in self.issues({"id": "1", "type": "x", "timestamp": "bad", "amount": "wat"})
            },
        )

    def test_input_is_not_mutated_on_failure(self):
        event = {"id": "1", "type": "x", "timestamp": "bad"}
        copy = dict(event)
        self.issues(event)
        self.assertEqual(copy, event)
