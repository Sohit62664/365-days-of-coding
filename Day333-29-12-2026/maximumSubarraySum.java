class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();

        long max = 0 ; 
        int left = 0 ;
        long wsum = 0 ;
        for(int i= 0 ;i< nums.length  ; i++ ){
            while(map.size() >= k || map.containsKey(nums[i])){
                map.put(nums[left] , map.get(nums[left]) - 1 );
                if(map.get(nums[left]) == 0){
                    map.remove(nums[left]);
                }
                wsum -= nums[left];
                left++;
            }
            map.put(nums[i] , map.getOrDefault(nums[i] , 0) + 1 );
            wsum += nums[i];
            if(map.size()== k){
                max = Math.max(max , wsum);
            }
        }
        return max ;
    }
}
