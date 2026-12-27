class Solution {
    public long findPermutationDifference(String s, String t) {
        // Store the indecis in map 
        HashMap<Character, ArrayList<Integer>> maps = new HashMap<>();
        HashMap<Character, ArrayList<Integer>> mapt = new HashMap<>();
        int n = s.length();
        for(int i =0 ; i< n ; i++){
            char s1= s.charAt(i);
            char t1= t.charAt(i);

            if(maps.containsKey(s1)){
                maps.get(s1).add(i);
            }else{
                maps.put(s1 , new ArrayList<Integer>());
                maps.get(s1).add(i);
            }
            if(mapt.containsKey(t1)){
                mapt.get(t1).add(i);
            }else{
                mapt.put(t1 , new ArrayList<Integer>());
                mapt.get(t1).add(i);
            }
        }   
        long ans = 0 ;
        for(char c : maps.keySet()){
            ArrayList s1 = maps.get(c);
            ArrayList t1 = mapt.get(c);

            for(int i =0 ; i< s1.size() ; i++ ){
                int ss1 = (int) s1.get(i);
                int tt1 = (int) t1.get(i);
                ans+= Math.abs(ss1-tt1);
            }
        }

        return ans ;
    }
}
