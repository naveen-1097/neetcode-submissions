class Solution {
    public int maxAreaOfIsland(int[][] grid) {

        int c = 0;
        Queue<int[]> queue = new LinkedList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j] == 1){
                    int ll[] = {i,j};
                    queue.add(ll);
                    c = Math.max(c,bfs(grid,queue));
                }
            }
        }
        return c;
        
    }

   int bfs(int[][] grid, Queue<int[]> queue){

        int c = 0;
        int i[] = {-1,1,0,0};
        int j[] = {0,0,-1,1};
    
        while(!queue.isEmpty()){
            int index[] = queue.poll();
            int ni = index[0];
            int nj = index[1];
                                            c++;

                        grid[ni][nj] = -1;
            for(int p = 0;p<=3;p++){
                int fi = ni+i[p];
        
                int fj = nj+j[p];
                if(fi<0 || fj<0 || fi>= grid.length|| fj>= grid[0].length
                || grid[fi][fj] !=1){
                    continue;
                }
                int ll[] = {fi,fj};
                    queue.add(ll);
                   grid[fi][fj] = -1;
            }
        }
    return c;
    }
}
