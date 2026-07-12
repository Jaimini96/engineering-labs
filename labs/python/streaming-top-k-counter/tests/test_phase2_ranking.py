import unittest

from topk import TopKCounter


class Phase2Ranking(unittest.TestCase):
    def test_descending_frequency(self):
        self.assertEqual(
            [("a", 3), ("b", 2), ("c", 1)],
            TopKCounter.from_items(3, ["a", "b", "c", "a", "b", "a"]).top(),
        )

    def test_ties_use_value_order(self):
        self.assertEqual(
            [("a", 1), ("m", 1), ("z", 1)],
            TopKCounter.from_items(3, ["z", "a", "m"]).top(),
        )

    def test_cutoff_tie_is_deterministic(self):
        self.assertEqual([("a", 1), ("b", 1)], TopKCounter.from_items(2, ["c", "b", "a"]).top())

    def test_top_is_repeatable(self):
        c = TopKCounter.from_items(2, ["b", "a", "a"])
        self.assertEqual(c.top(), c.top())

    def test_snapshot_does_not_alias_state(self):
        c = TopKCounter.from_items(2, ["a", "b"])
        snapshot = c.top()
        c.add("a", 2)
        self.assertEqual([("a", 1), ("b", 1)], snapshot)
