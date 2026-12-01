class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        // Reverse all edges and apply Kahn's Algorithm,
        // starting from terminal nodes (original outdegree = 0).
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        Queue<Integer> q = new ArrayDeque<>();
        ArrayList<Integer> res = new ArrayList<>();
        int n = graph.length;
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            if (graph[i].length == 0) {
                q.offer(i);
                res.add(i); // terminal node is also a safe node
            }
        }
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < graph[i].length; j++) {
                adj.get(graph[i][j]).add(i);
                indegree[i]++;
            }
        }

        while (!q.isEmpty()) {
            int node = q.poll();

            for (int it : adj.get(node)) {
                indegree[it]--;
                if (indegree[it] == 0) { //means its a safe node since it will eventually reach to terminal is original order of graph
                    q.offer(it);
                    res.add(it);
                }
            }
        }

        Collections.sort(res);
        return res;

    }
}