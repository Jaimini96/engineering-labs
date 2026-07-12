import unittest

from evaluator import ConfigurationError, FeatureFlag


class Phase4Validation(unittest.TestCase):
    def test_invalid_percentage_is_rejected(self):
        self.assertRaises(ConfigurationError, FeatureFlag, {"default": False, "percentage": 101})

    def test_unknown_operator_is_rejected(self):
        self.assertRaises(
            ConfigurationError,
            FeatureFlag,
            {
                "default": False,
                "rules": [{"attribute": "x", "op": "wat", "value": 1, "result": True}],
            },
        )

    def test_target_explanation(self):
        self.assertEqual(
            (True, "target:u"),
            FeatureFlag({"default": False, "targets": {"u": True}}).explain({"key": "u"}),
        )

    def test_default_explanation(self):
        self.assertEqual((False, "default"), FeatureFlag({"default": False}).explain({"key": "u"}))
