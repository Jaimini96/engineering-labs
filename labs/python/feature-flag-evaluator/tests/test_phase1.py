import unittest

from evaluator import FeatureFlag


class Phase1Targeting(unittest.TestCase):
    def test_false_default(self):
        self.assertFalse(FeatureFlag({"default": False}).evaluate({"key": "u"}))

    def test_true_default(self):
        self.assertTrue(FeatureFlag({"default": True}).evaluate({"key": "u"}))

    def test_explicit_enable_overrides_default(self):
        self.assertTrue(
            FeatureFlag({"default": False, "targets": {"u": True}}).evaluate({"key": "u"})
        )

    def test_explicit_disable_overrides_default(self):
        self.assertFalse(
            FeatureFlag({"default": True, "targets": {"u": False}}).evaluate({"key": "u"})
        )

    def test_missing_user_key_uses_default(self):
        self.assertTrue(FeatureFlag({"default": True}).evaluate({}))
