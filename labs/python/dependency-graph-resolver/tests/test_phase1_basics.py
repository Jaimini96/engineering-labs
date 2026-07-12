import unittest

from resolver import resolve


class Phase1Basics(unittest.TestCase):
    def test_empty_graph(self):
        self.assertEqual([], resolve({}))

    def test_single_node(self):
        self.assertEqual(["api"], resolve({"api": []}))

    def test_dependency_precedes_dependant(self):
        self.assertEqual(["db", "api"], resolve({"api": ["db"], "db": []}))

    def test_transitive_chain(self):
        self.assertEqual(
            ["db", "service", "api"],
            resolve({"api": ["service"], "service": ["db"], "db": []}),
        )

    def test_shared_dependency_appears_once(self):
        self.assertEqual(
            ["base", "left", "right"],
            resolve({"right": ["base"], "left": ["base"], "base": []}),
        )
