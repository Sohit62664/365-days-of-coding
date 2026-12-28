class Solution {
    public int maxProfit(int[] nums) {
        int profit = 0 ;
        int mincost = nums[0];

        for(int i =0 ; i< nums.length ; i++){
            profit = Math.max(profit , nums[i]- mincost);
            mincost = Math.min(nums[i] , mincost);
        }

        return profit ;
    }
}
