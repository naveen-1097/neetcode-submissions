class Solution {
    public int countComponents(int n, int[][] edges) {

        int visit[] = new int[n];

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        for(int i=0;i<n;i++){
             ArrayList<Integer> a= new ArrayList<>();
             list.add(a);    
        }

        for(int edge[]: edges){
            ArrayList<Integer> a = list.get(edge[0]);
            a.add(edge[1]);
             ArrayList<Integer> b = list.get(edge[1]);
            b.add(edge[0]);
        }
        int c= 0 ;
        for(int i=0;i<n;i++){
            if(visit[i]!=1){
                c++;
                dfs(visit,i,list);
            }
        }
        return c;

    }
    void dfs(int visit[],int i,ArrayList<ArrayList<Integer>> list){
        visit[i] = 1;

        for(int a: list.get(i)){
            if(visit[a]!=1){
            dfs(visit,a,list);
            }
        }
    }
}
