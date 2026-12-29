class Solution {
    public int maxSubArray(int[] nums) {
        int currsum = 0 ;
        int maxsum = Integer.MIN_VALUE;

        for(int i = 0 ; i< nums.length ; i++){
            currsum = Math.max(nums[i] , currsum + nums[i] ); // new start or previous continue
            maxsum = Math.max(maxsum , currsum );
        }

        return maxsum ;
    }
}
