class Solution {
    public int longestIncreasingPath(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;
        int vis[][] = new int[m][n];
        int c = 0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                c = Math.max(c,dfs(i,j,vis,matrix,0,Integer.MIN_VALUE));
            }
        }
        return c;
        
    }
    int dfs(int i,int j, int[][]visit,int[][] matrix,int c, int prev){

       
        if(i<0 || j<0 || i>=visit.length || j>= visit[0].length || prev>=matrix[i][j]){
            return 0;
        }
         if(visit[i][j]!=0){
            return visit[i][j];
        }
        //c++;
        //visit[i][j] =1;
        //if(i<visit.length-1 && matrix[i][j]<matrix[i+1][j]){
       int up = dfs(i+1,j,visit,matrix,c,matrix[i][j]);
        int left =  dfs(i-1,j,visit,matrix,c,matrix[i][j]);
         int down =  dfs(i,j-1,visit,matrix,c,matrix[i][j]);      int right = dfs(i,j+1,visit,matrix,c,matrix[i][j]);
        
        //}
        //if(i<1 && matrix[i][j]<matrix[i-1][j]){
        //}
        //if(j<1 && matrix[i][j]<matrix[i][j-1]){
        //}
        //if(j<visit[0].length-1 && matrix[i][j]<matrix[i][j+1]){
        //}
                //visit[i][j] =0;
                return visit[i][j]= 1+Math.max(Math.max(Math.max(up,left),down),right);

    }
}
