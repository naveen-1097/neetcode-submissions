class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        Deque<Integer> dq = new LinkedList<>();
        int[] res = new int[nums.length-k+1];
        int c =0;
       for(int i=0;i<nums.length;i++){

            while(!dq.isEmpty() && dq.peekFirst()<=i-k){
                                                                          System.out.println("remove f "+i+"-- "+dq.peekFirst());
                dq.removeFirst();
            
            }
            while(!dq.isEmpty() && nums[dq.peekLast()]<=nums[i]){

                                dq.removeLast();
            }
            dq.addLast(i);
            if(i+1>=k){
               res[c++] =  nums[dq.peekFirst()];    
            }

       }
       return res;

    }
}
