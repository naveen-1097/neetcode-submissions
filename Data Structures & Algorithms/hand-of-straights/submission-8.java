class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {

        TreeMap<Integer,Integer> a = new TreeMap<>();
            //    PriorityQueue pq = new PriorityQueue<>();
        for(int i=0;i<hand.length;i++){
            a.put(hand[i],a.getOrDefault(hand[i],0)+1);
            //a.add(hand[i]);
        }

        while(!a.isEmpty()){
        //System.out.println("peek = " + pq.peek()
    //+ ", frequency = " + a.get(pq.peek()));
            int v = (int)a.firstKey();
            for(int i = v; i < v + groupSize; i++){

                if(!a.containsKey(i)){
                    return false;
                }

                a.put(i, a.get(i) - 1);

                if(a.get(i) == 0){
                    a.remove(i);
                }
            }
        }
        return true;

    }   
    boolean check(int v, int size, HashMap<Integer,Integer> a){
               // System.out.println(v+" "+size);

        for(int i=v;i<v+size;i++){
                            System.out.println(i+" "+size);

        System.out.println(i);

        if(a.get(i)==null ||a.get(i)==0){
                return false;
        }
         a.put(i,a.getOrDefault(i,0)-1);
        }
        return true;
    }
}
