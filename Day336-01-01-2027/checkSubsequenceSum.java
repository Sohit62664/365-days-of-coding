class Solution {
    Boolean [][] dp ;
    public boolean checkSubsequenceSum(int[] arr, int k) {
        // code here
        int n= arr.length;
        
        dp= new Boolean[n+1][k+1];
        return f(n-1  , arr , k );
    }
    
    boolean f(int i  ,int [] arr , int tar ){
        if(i<0) return tar==0 ;
        
        if(tar == 0) return true ;
        
        if(dp[i][tar] != null) return dp[i][tar];
        
        boolean nottake = f(i-1 , arr , tar);
        boolean take = false ;
        
        
        if(arr[i] <= tar){
            take = f(i-1 , arr , tar - arr[i]);
        }
        
        return dp[i][tar] = nottake|| take ;
    }
}
