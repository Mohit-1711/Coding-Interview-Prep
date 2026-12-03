class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        ArrayList<List<Integer>> res = new ArrayList<>();
        ArrayList<Integer> temp = new ArrayList<>();

        temp.add(0);

        dfs(0, res, temp, graph);

        return res;
    }

    public void dfs(int node, ArrayList<List<Integer>> res, ArrayList<Integer> temp, int[][] graph) {

        if (node == graph.length - 1) {
            res.add(new ArrayList<>(temp));
            return;
        }

        for (int it : graph[node]) {
            temp.add(it);

            dfs(it, res, temp, graph);

            temp.remove(temp.size() - 1);
        }
    }
}