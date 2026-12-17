class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
HashMap<Integer,Integer> h = new HashMap<>();

        for(int i=0;i<nums.length;i++){
                h.put(nums[i],h.getOrDefault(nums[i],0)+1);
        }
        int c= 0;
        for(Integer l: h.keySet()){
            pq.add(new int[]{l,h.get(l)});
            c++;
            if(c>k){
                pq.poll();
            }
        }
        int m = pq.size();
        int ans[] = new int[m];
        c=0;
        while(!pq.isEmpty()){
           int r[]= pq.poll();
            ans[c++] =r[0] ;
        }
        return ans;

        
    }
}
