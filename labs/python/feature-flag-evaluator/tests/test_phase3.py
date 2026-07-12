import unittest

from evaluator import FeatureFlag


class Phase3Rules(unittest.TestCase):
    def test_equality_rule(self):
        flag = FeatureFlag(
            {
                "default": False,
                "rules": [{"attribute": "country", "op": "eq", "value": "IN", "result": True}],
            }
        )
        self.assertTrue(flag.evaluate({"key": "u", "country": "IN"}))

    def test_membership_rule(self):
        flag = FeatureFlag(
            {
                "default": False,
                "rules": [
                    {"attribute": "tier", "op": "in", "value": ["pro", "team"], "result": True}
                ],
            }
        )
        self.assertTrue(flag.evaluate({"key": "u", "tier": "pro"}))

    def test_first_matching_rule_wins(self):
        flag = FeatureFlag(
            {
                "default": False,
                "rules": [
                    {"attribute": "tier", "op": "eq", "value": "pro", "result": False},
                    {"attribute": "tier", "op": "eq", "value": "pro", "result": True},
                ],
            }
        )
        self.assertFalse(flag.evaluate({"key": "u", "tier": "pro"}))

    def test_missing_attribute_does_not_match(self):
        flag = FeatureFlag(
            {
                "default": False,
                "rules": [{"attribute": "tier", "op": "eq", "value": "pro", "result": True}],
            }
        )
        self.assertFalse(flag.evaluate({"key": "u"}))
