class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source==destination){
            return true;
        }
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i =0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i =0;i<edges.length;i++){
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[n];
        q.offer(source);
        visited[source] = true;

        while(!q.isEmpty()){
            int node = q.poll();

            for(int it : adj.get(node)){
                if(it==destination){
                    return true;
                }
                if(!visited[it]){
                    visited[it]=true;
                    q.offer(it);
                }              
            }
        }
        return false;

    }
}