class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> res = new ArrayList<>();
        gen(n, 0,0, "",res);
        return res;
        
    }
    void gen(int n, int c, int o, String s, List<String> res){

        //  if(c>o){
        //     return;
        // }
        if(s.length()>= 2*n){
            if(o==c){
                res.add(s);
            }
            return;
        }
       if(o<n){
       gen(n, c,o+1, s+"(",res);
       }
       if(c<o){
       gen(n, c+1,o, s+")",res);
       }
    }

}
