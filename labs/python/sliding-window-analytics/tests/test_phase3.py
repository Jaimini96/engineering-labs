import unittest

from window import SlidingWindow


class Phase3Ordering(unittest.TestCase):
    def test_late_event_is_rejected(self):
        w = SlidingWindow(10)
        w.add(2, 1)
        self.assertRaises(ValueError, w.add, 1, 2)

    def test_equal_timestamps_are_allowed(self):
        w = SlidingWindow(10)
        w.add(1, 1)
        w.add(1, 2)
        self.assertEqual(2, w.snapshot(1).count)

    def test_snapshot_cannot_move_backwards(self):
        w = SlidingWindow(10)
        w.snapshot(5)
        self.assertRaises(ValueError, w.snapshot, 4)

    def test_add_before_last_snapshot_is_rejected(self):
        w = SlidingWindow(10)
        w.snapshot(5)
        self.assertRaises(ValueError, w.add, 4, 1)
