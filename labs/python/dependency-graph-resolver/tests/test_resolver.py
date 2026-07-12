import unittest
from resolver import DependencyCycleError, resolve


class Phase1(unittest.TestCase):
    def test_dependencies_precede_dependants(self):
        result = resolve({"api": ["auth", "db"], "auth": ["db"], "db": []})
        self.assertEqual({"api", "auth", "db"}, set(result))
        self.assertLess(result.index("db"), result.index("auth"))
        self.assertLess(result.index("auth"), result.index("api"))

    def test_shared_dependency_appears_once(self):
        self.assertEqual(["base", "left", "right"], resolve({"right": ["base"], "left": ["base"], "base": []}))


class Phase2(unittest.TestCase):
    def test_includes_referenced_nodes_and_is_deterministic(self):
        graph = {"web": ["cache", "db"]}
        self.assertEqual(["cache", "db", "web"], resolve(graph))
        self.assertEqual(resolve(graph), resolve(graph))

    def test_does_not_mutate_input(self):
        graph = {"app": ["db"]}; snapshot = {k: list(v) for k, v in graph.items()}
        resolve(graph)
        self.assertEqual(snapshot, graph)


class Phase3(unittest.TestCase):
    def test_reports_a_closed_cycle_path(self):
        with self.assertRaises(DependencyCycleError) as caught:
            resolve({"a": ["b"], "b": ["c"], "c": ["a"]})
        cycle = caught.exception.cycle
        self.assertGreaterEqual(len(cycle), 4)
        self.assertEqual(cycle[0], cycle[-1])
        self.assertEqual({"a", "b", "c"}, set(cycle))

    def test_handles_a_deep_graph_without_recursion_failure(self):
        graph = {str(i): [str(i - 1)] for i in range(1, 1500)}
        graph["0"] = []
        result = resolve(graph)
        self.assertEqual("0", result[0]); self.assertEqual("1499", result[-1])
