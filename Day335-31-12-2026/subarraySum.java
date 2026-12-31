class Solution {
    static ArrayList<Integer> subarraySum(int[] nums, int k) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        
        HashMap<Integer , Integer> map  = new HashMap<>();
        int n = nums.length ;
        int sum = 0 ; 
        map.put(0 , -1);
        
        for(int i = 0 ; i < n ; i ++ ){
            sum+= nums[i];
            if(map.containsKey(sum-k)){
                // for(int j = map.get(sum-k)+ 1 ; j <= i ; j++){
                //     ans.add(j);
                // }
                
                ans.add(map.get(sum-k)+2);
                ans.add(i+1);
                return ans ;
            }
            map.putIfAbsent(sum , i);
        }
        
        ans.add(-1);
        return ans ;
    }
}
