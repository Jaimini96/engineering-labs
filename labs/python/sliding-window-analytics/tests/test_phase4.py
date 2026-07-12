import unittest

from window import SlidingWindow


class Phase4Scale(unittest.TestCase):
    def test_large_stream(self):
        w = SlidingWindow(100)
        [w.add(i, 1) for i in range(10000)]
        self.assertEqual(100, w.snapshot(9999).count)

    def test_eviction_updates_total(self):
        w = SlidingWindow(2)
        w.add(0, 10)
        w.add(1, 1)
        self.assertEqual(1, w.snapshot(2).total)

    def test_repeated_snapshots_are_stable(self):
        w = SlidingWindow(2)
        w.add(1, 1)
        self.assertEqual(w.snapshot(1), w.snapshot(1))

    def test_invalid_width(self):
        self.assertRaises(ValueError, SlidingWindow, 0)
