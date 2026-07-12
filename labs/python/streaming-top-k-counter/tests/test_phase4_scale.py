import unittest

from topk import TopKCounter


class Phase4Scale(unittest.TestCase):
    def test_high_cardinality_exact_result(self):
        c = TopKCounter(5)
        for value in range(10000):
            c.add(value)
        for value in range(5):
            c.add(value, 10)
        self.assertEqual([(0, 11), (1, 11), (2, 11), (3, 11), (4, 11)], c.top())

    def test_large_weights_remain_exact(self):
        c = TopKCounter(1)
        c.add("x", 10**18)
        self.assertEqual([("x", 10**18)], c.top())

    def test_many_updates_to_one_key(self):
        c = TopKCounter(1)
        for _ in range(20000):
            c.add("x")
        self.assertEqual([("x", 20000)], c.top())

    def test_large_merge_preserves_total(self):
        a = TopKCounter(1)
        b = TopKCounter(1)
        a.add("x", 10**12)
        b.add("x", 10**12)
        a.merge(b)
        self.assertEqual([("x", 2 * 10**12)], a.top())
