import unittest

from evaluator import FeatureFlag


class Phase2Rollout(unittest.TestCase):
    def test_zero_percent_disables_everyone(self):
        self.assertFalse(FeatureFlag({"default": False, "percentage": 0}).evaluate({"key": "u"}))

    def test_hundred_percent_enables_everyone(self):
        self.assertTrue(FeatureFlag({"default": False, "percentage": 100}).evaluate({"key": "u"}))

    def test_same_key_is_stable(self):
        flag = FeatureFlag({"default": False, "percentage": 50, "salt": "x"})
        self.assertEqual(flag.evaluate({"key": "u"}), flag.evaluate({"key": "u"}))

    def test_salt_changes_assignment_space(self):
        a = FeatureFlag({"default": False, "percentage": 50, "salt": "a"})
        b = FeatureFlag({"default": False, "percentage": 50, "salt": "b"})
        self.assertTrue(
            any(a.evaluate({"key": str(i)}) != b.evaluate({"key": str(i)}) for i in range(100))
        )
