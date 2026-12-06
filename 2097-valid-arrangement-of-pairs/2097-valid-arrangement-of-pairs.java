
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Stack<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate in/out degrees
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.putIfAbsent(u, new Stack<>());
            graph.get(u).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting vertex
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Find Eulerian path using DFS
        List<Integer> path = new ArrayList<>();
        dfs(start, graph, path);

        // Reverse the path
        Collections.reverse(path);

        // Convert vertices into pairs
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }

    private void dfs(int node,
                     Map<Integer, Stack<Integer>> graph,
                     List<Integer> path) {

        Stack<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {
            int next = edges.pop();
            dfs(next, graph, path);
        }

        path.add(node);
    }
}
