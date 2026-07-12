import unittest

from runner import TaskRunner


class Phase4Deadline(unittest.TestCase):
    def test_expired_deadline_prevents_start(self):
        self.assertRaises(
            TimeoutError, TaskRunner(2, clock=lambda: 10).run, lambda: "ok", deadline=10
        )

    def test_deadline_before_retry_stops(self):
        times = iter([0, 0, 2])
        runner = TaskRunner(2, clock=lambda: next(times))
        self.assertRaises(
            TimeoutError, runner.run, lambda: (_ for _ in ()).throw(ValueError()), deadline=1
        )

    def test_invalid_attempt_count(self):
        self.assertRaises(ValueError, TaskRunner, 0)

    def test_no_delay_after_final_failure(self):
        delays = []
        runner = TaskRunner(1, sleep=delays.append)
        self.assertRaises(Exception, runner.run, lambda: (_ for _ in ()).throw(ValueError()))
        self.assertEqual([], delays)
