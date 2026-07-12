import unittest

from resolver import DependencyCycleError, resolve


class Phase3Cycles(unittest.TestCase):
    def assert_closed(self, graph):
        with self.assertRaises(DependencyCycleError) as caught:
            resolve(graph)
        cycle = caught.exception.cycle
        self.assertGreaterEqual(len(cycle), 2)
        self.assertEqual(cycle[0], cycle[-1])
        return cycle

    def test_self_cycle(self):
        self.assertEqual(("a", "a"), self.assert_closed({"a": ["a"]}))

    def test_three_node_cycle(self):
        self.assertEqual(
            {"a", "b", "c"},
            set(self.assert_closed({"a": ["b"], "b": ["c"], "c": ["a"]})),
        )

    def test_cycle_excludes_acyclic_prefix(self):
        self.assertNotIn("root", self.assert_closed({"root": ["a"], "a": ["b"], "b": ["a"]}))

    def test_message_contains_cycle_nodes(self):
        with self.assertRaisesRegex(DependencyCycleError, "a.*b.*a"):
            resolve({"a": ["b"], "b": ["a"]})

    def test_disconnected_cycle_is_still_detected(self):
        self.assert_closed({"ok": [], "x": ["y"], "y": ["x"]})
