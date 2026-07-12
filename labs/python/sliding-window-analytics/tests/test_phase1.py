import unittest

from window import SlidingWindow


class Phase1Boundaries(unittest.TestCase):
    def test_empty(self):
        self.assertEqual(0, SlidingWindow(10).snapshot(0).count)

    def test_recent_event_is_included(self):
        w = SlidingWindow(10)
        w.add(5, 1)
        self.assertEqual(1, w.snapshot(10).count)

    def test_left_boundary_is_excluded(self):
        w = SlidingWindow(10)
        w.add(0, 1)
        self.assertEqual(0, w.snapshot(10).count)

    def test_just_inside_boundary_is_included(self):
        w = SlidingWindow(10)
        w.add(0.001, 1)
        self.assertEqual(1, w.snapshot(10).count)
