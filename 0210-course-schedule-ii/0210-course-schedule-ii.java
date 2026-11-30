class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        //topological sort
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < prerequisites.length; i++) {
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        int[] indegree = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            for (int node : adj.get(i)) {
                indegree[node]++;
            }
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }
        int[] ans = new int[numCourses];
        int i = 0;
        while (!q.isEmpty()) {
            int node = q.poll();
            ans[i++] = node;
            for (int it : adj.get(node)) {
                indegree[it]--;

                if (indegree[it] == 0) {
                    q.add(it);
                }
            }
        }
        if (i != numCourses) { //basically if it has a cycle, then i wont be pointing to the last index after while loop so return empty array
            return new int[0];
        }
        return ans;
    }
}