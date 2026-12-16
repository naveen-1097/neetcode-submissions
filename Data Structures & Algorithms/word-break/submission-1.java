class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {

        boolean [] mem = new boolean[s.length()+1];

        mem[0] = true;
        for(int i= 0;i<s.length();i++){
            for(int j=1;j<=i+1;j++){
                String ss= s.substring(j-1,i+1);
                                    //System.out.println("i= "+i+"j= "+ j+"  "+ ss+" "+mem[j-1]  );

                if(mem[j-1]==true && wordDict.contains(ss)){
         //           System.out.println(ss);
                    mem[i+1] = true;
                    break;
                } 
            }
        }
        return mem[s.length()];
        
    }
}
