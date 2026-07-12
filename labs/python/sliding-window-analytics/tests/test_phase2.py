import unittest

from window import SlidingWindow


class Phase2Aggregates(unittest.TestCase):
    def sample(self):
        w = SlidingWindow(10)
        w.add(1, 3)
        w.add(2, -1)
        w.add(3, 5)
        return w

    def test_sum(self):
        self.assertEqual(7, self.sample().snapshot(3).total)

    def test_minimum(self):
        self.assertEqual(-1, self.sample().snapshot(3).minimum)

    def test_maximum(self):
        self.assertEqual(5, self.sample().snapshot(3).maximum)

    def test_empty_min_max(self):
        snapshot = SlidingWindow(1).snapshot(0)
        self.assertIsNone(snapshot.minimum)
        self.assertIsNone(snapshot.maximum)
