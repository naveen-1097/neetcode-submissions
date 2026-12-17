class TimeMap {

class Pair{
    String value;
    int time;
}

HashMap<String,ArrayList<Pair>> hash;
    public TimeMap() {
         hash = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        Pair p = new Pair();
            p.value = value;
            p.time = timestamp;
        if(hash.get(key)==null){
            ArrayList<Pair> arr= new ArrayList<>();
            arr.add(p);
            hash.put(key,arr);
            return;
        }
        ArrayList<Pair> arr = hash.get(key);
        arr.add(p);
    }
    
    public String get(String key, int timestamp) {
           ArrayList<Pair> arr = hash.get(key);
          if(arr==null){
            return "";
          }
          return find(arr,timestamp);
        
    }
       String find(ArrayList<Pair> arr, int time){
        int l=0;
        int h = arr.size()-1;
        String ans = "";
        while(l<=h){
            int m = (l+h)/2;
            Pair p = arr.get(m);
            if(p.time == time){
                 return p.value;
            }
            else if(p.time > time){
                                h= m-1;

            }
            else{
                                l = m+1;

                                ans = p.value;

            }
        }
        return ans;

       } 


}
