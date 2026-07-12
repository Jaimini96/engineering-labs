import unittest

from runner import RetryExhaustedError, TaskRunner


class Phase1Attempts(unittest.TestCase):
    def test_first_success(self):
        self.assertEqual("ok", TaskRunner(3).run(lambda: "ok").value)

    def test_attempt_count_on_success(self):
        self.assertEqual(1, TaskRunner(3).run(lambda: "ok").attempts)

    def test_retries_until_success(self):
        calls = iter([ValueError(), ValueError(), "ok"])
        self.assertEqual(
            3,
            TaskRunner(3)
            .run(
                lambda: (lambda x: (_ for _ in ()).throw(x) if isinstance(x, Exception) else x)(
                    next(calls)
                )
            )
            .attempts,
        )

    def test_exhaustion_exposes_last_error(self):
        with self.assertRaises(RetryExhaustedError) as caught:
            TaskRunner(2).run(lambda: (_ for _ in ()).throw(ValueError("x")))
        self.assertEqual(2, caught.exception.attempts)
        self.assertIsInstance(caught.exception.last_error, ValueError)
