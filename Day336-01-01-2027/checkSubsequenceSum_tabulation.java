class Solution {
    boolean [][] dp ;
    public boolean checkSubsequenceSum(int[] arr, int k) {
        // code here
        int n= arr.length;
        
        dp= new boolean[n+2][k+2];
        //shifted index techi
        
        for(int i =0 ; i < n+2 ; i++){
            dp[i][0] = true ;
        }
        if (arr[0] <= k) {
                    dp[0][arr[0]] = true;
                }
        
        for(int i= 1 ; i< n ; i++ ){
            for(int tar = 0 ; tar <= k ; tar++){
                
                boolean nottake = dp[i-1][tar];
                boolean take = false ;
                
                
                if(arr[i] <= tar){
                    take =  dp[i-1][tar-arr[i]];
                }
                dp[i][tar] = nottake|| take ;
            }
        }
        
        return dp[n-1][k];
        
        // return f(n-1  , arr , k );
    }
    
    // boolean f(int i  ,int [] arr , int tar ){
    //     if(i<0) return tar==0 ;
        
    //     if(tar == 0) return true ;
        
    //     if(dp[i][tar] != null) return dp[i][tar];
        
    //     boolean nottake = f(i-1 , arr , tar);
    //     boolean take = false ;
        
        
    //     if(arr[i] <= tar){
    //         take = f(i-1 , arr , tar - arr[i]);
    //     }
        
    //     return dp[i][tar] = nottake|| take ;
    // }
}
