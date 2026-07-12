import unittest

from runner import TaskRunner


class Phase3Backoff(unittest.TestCase):
    def test_delay_is_injected(self):
        delays = []
        count = [0]
        runner = TaskRunner(2, delay_for=lambda retry: retry * 0.5, sleep=delays.append)
        runner.run(
            lambda: "ok"
            if (count.__setitem__(0, count[0] + 1) or count[0]) == 2
            else (_ for _ in ()).throw(ValueError())
        )
        self.assertEqual([0.5], delays)

    def test_result_records_delays(self):
        count = [0]
        runner = TaskRunner(2, delay_for=lambda retry: 2)
        result = runner.run(
            lambda: "ok"
            if (count.__setitem__(0, count[0] + 1) or count[0]) == 2
            else (_ for _ in ()).throw(ValueError())
        )
        self.assertEqual((2,), result.delays)

    def test_cancelled_before_start(self):
        self.assertRaises(InterruptedError, TaskRunner(2).run, lambda: "ok", lambda: True)

    def test_cancelled_before_retry(self):
        self.assertRaises(
            InterruptedError,
            TaskRunner(2).run,
            lambda: (_ for _ in ()).throw(ValueError()),
            lambda: True,
        )
