import unittest

from topk import TopKCounter


class Phase1Counting(unittest.TestCase):
    def test_rejects_non_positive_k(self):
        for k in (0, -1):
            with self.assertRaises(ValueError):
                TopKCounter(k)

    def test_empty_counter_has_empty_top(self):
        self.assertEqual([], TopKCounter(3).top())

    def test_counts_repeated_items(self):
        self.assertEqual([("a", 3)], TopKCounter.from_items(2, ["a", "a", "a"]).top())

    def test_returns_at_most_k_items(self):
        self.assertEqual(2, len(TopKCounter.from_items(2, ["a", "b", "c"]).top()))

    def test_weighted_add(self):
        c = TopKCounter(2)
        c.add("a", 5)
        self.assertEqual([("a", 5)], c.top())

    def test_rejects_non_positive_count(self):
        c = TopKCounter(2)
        for count in (0, -1):
            with self.assertRaises(ValueError):
                c.add("a", count)
