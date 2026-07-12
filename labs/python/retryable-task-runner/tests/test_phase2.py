import unittest

from runner import TaskRunner


class Phase2Classification(unittest.TestCase):
    def test_non_retryable_is_raised_immediately(self):
        calls = []
        runner = TaskRunner(3, retry_if=lambda exc: False)

        def fail():
            calls.append(1)
            raise RuntimeError("stop")

        self.assertRaises(RuntimeError, runner.run, fail)
        self.assertEqual(1, len(calls))

    def test_predicate_receives_exception(self):
        seen = []
        runner = TaskRunner(2, retry_if=lambda exc: seen.append(type(exc)) or False)
        self.assertRaises(KeyError, runner.run, lambda: (_ for _ in ()).throw(KeyError()))
        self.assertEqual([KeyError], seen)

    def test_retryable_exception_is_retried(self):
        count = [0]
        runner = TaskRunner(2, retry_if=lambda exc: isinstance(exc, ValueError))
        result = runner.run(
            lambda: "ok"
            if (count.__setitem__(0, count[0] + 1) or count[0]) == 2
            else (_ for _ in ()).throw(ValueError())
        )
        self.assertEqual(2, result.attempts)

    def test_base_exceptions_are_not_caught(self):
        self.assertRaises(
            KeyboardInterrupt, TaskRunner(2).run, lambda: (_ for _ in ()).throw(KeyboardInterrupt())
        )
