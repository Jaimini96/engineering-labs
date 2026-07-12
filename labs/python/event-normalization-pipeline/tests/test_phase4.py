import unittest

from normalizer import Normalizer


class Phase4Batch(unittest.TestCase):
    def setUp(self):
        self.n = Normalizer()
        self.good = {"id": "1", "type": "x", "timestamp": "2026-01-01T00:00:00Z"}

    def test_empty_batch(self):
        self.assertEqual(([], []), self.n.normalize_batch([]))

    def test_valid_order_is_preserved(self):
        valid, errors = self.n.normalize_batch([self.good, {**self.good, "id": "2"}])
        self.assertEqual(["1", "2"], [e["id"] for e in valid])
        self.assertEqual([], errors)

    def test_invalid_event_does_not_block_valid_neighbor(self):
        valid, errors = self.n.normalize_batch([{}, self.good])
        self.assertEqual(["1"], [e["id"] for e in valid])
        self.assertEqual(0, errors[0][0])

    def test_multiple_failures_keep_input_indices(self):
        _, errors = self.n.normalize_batch([{}, self.good, {}])
        self.assertEqual([0, 2], [e[0] for e in errors])
