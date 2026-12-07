class Solution {
    Boolean [][] dp ;
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0 ;
        for(int i= 0 ; i< n ; i++ ){
            sum+= nums[i];
        }

        dp = new Boolean [n+1][sum/2 + 1];
        if(sum%2 != 0)  return false;

        return f(n-1 , sum/2 , nums);
    }

    boolean f(int i , int target , int [] nums){
        if(target == 0) return true;
        if(i<0) return false ;
        if(dp[i][target] != null) return dp[i][target] ;
        boolean np = f(i-1 , target , nums );
        boolean pi = false ;
        if(nums[i] <= target){
            pi = f(i-1 , target- nums[i] , nums);
        }

        return dp[i][target] = np || pi;
    }

    
}
