class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        
        ArrayList<ArrayList<Integer>> aa = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
               aa.add(new ArrayList<>()); 
        }
                int[] indegree = new int[numCourses];
        for(int pre[] :prerequisites){

            int a1 = pre[0];
            int a2 = pre[1];
            ArrayList<Integer> ab = aa.get(a2);
            ab.add(a1);
            indegree[a1]++;
                    //indegree.put(a2,indegree.getOrDefault(a2,0)+1);
        }
        
        Queue<Integer> q =new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0){
                q.add(i);
            }    
        }
        int res[] = new int[numCourses];
        //int y=0;
        int k=0;
        while(!q.isEmpty()){
            int m = q.poll();
            res[k] = m;
                        k++;

            for(int sd: aa.get(m)){
        indegree[sd]--;                                               if(indegree[sd]==0){
                                                                            q.add(sd);

            }

        }
        }
        if(k!=numCourses){
            return new int[0];
        }
        return res;


    }
}
