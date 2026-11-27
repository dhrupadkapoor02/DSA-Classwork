public class _685_Redundant_Connection_2 {
      int[] parent;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public int[] findRedundantDirectedConnection(int[][] edges) {

        int n = edges.length;

        int[] indegree = new int[n + 1];

        int[] parentEdge1 = null;
        int[] parentEdge2 = null;

        // Step 1: Detect a node with two parents
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            if (indegree[v] == 0) {
                indegree[v] = u;
            } else {
                parentEdge1 = new int[]{indegree[v], v};
                parentEdge2 = edge;
            }
        }

        // Step 2: Initialize DSU
        parent = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            parent[i] = i;
        }

        // Step 3: Detect cycle using Union Find
        for (int[] edge : edges) {

            // Skip the second edge if a node has two parents
            if (edge == parentEdge2) {
                continue;
            }

            int rootU = find(edge[0]);
            int rootV = find(edge[1]);

            if (rootU == rootV) {

                // Case 1: Two parents and cycle
                if (parentEdge1 != null) {
                    return parentEdge1;
                }

                // Case 2: Only cycle
                return edge;
            }

            parent[rootU] = rootV;
        }

        // Case 3: Two parents but no cycle
        return parentEdge2;
    }
}
