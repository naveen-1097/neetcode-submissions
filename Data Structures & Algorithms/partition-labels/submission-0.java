class Solution {
    public List<Integer> partitionLabels(String s) {
HashMap<Character,Integer> h = new HashMap<>();
        for(int i=0;i<s.length();i++){
            h.put(s.charAt(i),i);
        }
        int l = 0;
        ArrayList<Integer> ans = new ArrayList<>();
        int end=0;
        int start = 0;
        while(l<s.length()){
            Character c = s.charAt(l);
                        int m1 =h.get(c);

         end = Math.max(m1,end);
         if(l == end){
                        ans.add(end-start+1);
                        start = end+1; 
         }

            // if(l == h1){
            //     l++;
            // }
            //else{
                            l++;

            //}
        }
        return ans;
        
    }
}
