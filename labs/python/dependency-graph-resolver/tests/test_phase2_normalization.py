import unittest

from resolver import resolve


class Phase2Normalization(unittest.TestCase):
    def test_includes_referenced_only_nodes(self):
        self.assertEqual(["cache", "db", "web"], resolve({"web": ["db", "cache"]}))

    def test_lexicographic_tie_breaking(self):
        self.assertEqual(["a", "m", "z"], resolve({"z": [], "a": [], "m": []}))

    def test_duplicate_edges_do_not_duplicate_nodes(self):
        self.assertEqual(["db", "api"], resolve({"api": ["db", "db"], "db": []}))

    def test_input_is_not_mutated(self):
        graph = {"app": ["db"]}
        snapshot = {k: list(v) for k, v in graph.items()}
        resolve(graph)
        self.assertEqual(snapshot, graph)

    def test_result_is_stable_across_input_order(self):
        self.assertEqual(resolve({"b": ["a"], "a": []}), resolve({"a": [], "b": ["a"]}))
