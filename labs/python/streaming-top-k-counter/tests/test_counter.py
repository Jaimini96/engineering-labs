import unittest
from topk import TopKCounter


class Phase1(unittest.TestCase):
    def test_counts_and_returns_only_k(self):
        counter = TopKCounter.from_items(2, ["red", "blue", "red", "green", "red", "blue"])
        self.assertEqual([("red", 3), ("blue", 2)], counter.top())

    def test_validates_arguments(self):
        with self.assertRaises(ValueError): TopKCounter(0)
        counter = TopKCounter(2)
        with self.assertRaises(ValueError): counter.add("x", 0)


class Phase2(unittest.TestCase):
    def test_ties_use_stable_value_order(self):
        counter = TopKCounter.from_items(3, ["z", "a", "m"])
        self.assertEqual([("a", 1), ("m", 1), ("z", 1)], counter.top())

    def test_snapshot_does_not_change_after_future_adds(self):
        counter = TopKCounter.from_items(2, ["a", "b"]); first = counter.top()
        counter.add("a", 2)
        self.assertEqual([("a", 1), ("b", 1)], first)


class Phase3(unittest.TestCase):
    def test_merge_combines_counts_without_aliasing(self):
        left = TopKCounter.from_items(2, ["a", "b"]); right = TopKCounter.from_items(2, ["b", "c", "c"])
        left.merge(right); right.add("a", 100)
        self.assertEqual([("b", 2), ("c", 2)], left.top())

    def test_large_cardinality_keeps_exact_result(self):
        counter = TopKCounter(5)
        for value in range(10_000): counter.add(value)
        for value in range(5): counter.add(value, 10)
        self.assertEqual([(0, 11), (1, 11), (2, 11), (3, 11), (4, 11)], counter.top())
