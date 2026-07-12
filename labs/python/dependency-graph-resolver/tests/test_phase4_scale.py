import unittest

from resolver import resolve


class Phase4Scale(unittest.TestCase):
    def test_deep_graph_avoids_recursion_limit(self):
        graph = {str(i): [str(i - 1)] for i in range(1, 3000)}
        graph["0"] = []
        result = resolve(graph)
        self.assertEqual("0", result[0])
        self.assertEqual("2999", result[-1])

    def test_wide_graph_is_deterministic(self):
        self.assertEqual(
            sorted(str(i) for i in range(1000)),
            resolve({str(i): [] for i in reversed(range(1000))}),
        )

    def test_large_fan_in_places_root_last(self):
        graph = {"root": [f"d{i:04}" for i in range(1000)]}
        result = resolve(graph)
        self.assertEqual("root", result[-1])
        self.assertEqual(1001, len(result))

    def test_each_node_appears_once_at_scale(self):
        graph = {str(i): [str(i // 2)] for i in range(1, 2000)}
        graph["0"] = []
        result = resolve(graph)
        self.assertEqual(len(result), len(set(result)))
