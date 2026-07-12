import unittest

from topk import TopKCounter


class Phase3Merge(unittest.TestCase):
    def test_merge_adds_counts(self):
        a = TopKCounter.from_items(3, ["a", "b"])
        b = TopKCounter.from_items(3, ["b", "c"])
        a.merge(b)
        self.assertEqual([("b", 2), ("a", 1), ("c", 1)], a.top())

    def test_merge_uses_all_counts_not_only_visible_top(self):
        a = TopKCounter(2)
        b = TopKCounter(1)
        for item in ["a", "b", "b", "c", "c", "c"]:
            b.add(item)
        a.merge(b)
        self.assertEqual([("c", 3), ("b", 2)], a.top())

    def test_source_changes_do_not_affect_destination(self):
        a = TopKCounter(2)
        b = TopKCounter.from_items(2, ["x"])
        a.merge(b)
        b.add("x", 10)
        self.assertEqual([("x", 1)], a.top())

    def test_merge_empty_counter_is_noop(self):
        a = TopKCounter.from_items(2, ["a"])
        a.merge(TopKCounter(2))
        self.assertEqual([("a", 1)], a.top())

    def test_self_merge_doubles_counts(self):
        a = TopKCounter.from_items(2, ["a", "a", "b"])
        a.merge(a)
        self.assertEqual([("a", 4), ("b", 2)], a.top())
