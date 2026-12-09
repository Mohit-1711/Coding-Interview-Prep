class Pair{
    int i;
    int j;
    int currTime;

    Pair(int i,int j,int currTime){
        this.i=i;
        this.j=j;
        this.currTime=currTime;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        Queue<Pair> q = new ArrayDeque<>();
        for(int i =0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    visited[i][j]=true;
                    q.offer(new Pair(i,j,0));
                }
                else if(grid[i][j]==0){
                    visited[i][j]=true;
                }
            }
        }
        int count=0;
        while(!q.isEmpty()){
            Pair p = q.poll();
            int i = p.i;
            int j = p.j;
            int currTime = p.currTime;
            count=currTime;

            //Up
            if(i-1>=0 && !visited[i-1][j]){
                visited[i-1][j] = true;
                q.offer(new Pair(i-1,j,currTime+1));
            }
            //down
            if(i+1<m && !visited[i+1][j]){
                visited[i+1][j] = true;
                q.offer(new Pair(i+1,j,currTime+1));
            }
            //left
            if(j-1>=0 && !visited[i][j-1]){
                visited[i][j-1] = true;
                q.offer(new Pair(i,j-1,currTime+1));
            }
            //right
            if(j+1<n && !visited[i][j+1]){
                visited[i][j+1] = true;
                q.offer(new Pair(i,j+1,currTime+1));
            }
        }

        for(int i =0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!visited[i][j]){
                    return -1;
                }
            }
        }
        return count;
    }
}