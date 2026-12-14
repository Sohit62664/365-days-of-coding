class Solution {
    int dp[][] ;
    public int longestGoodSubsequence(int[] nums) {
        int count = 0 ; 
        int n = nums.length;
        if(n== 1) return 1 ;

        dp = new int[n+1][n+1];

        for(int [] x : dp){
            Arrays.fill(x , -1);
        }
        return f(0 , 0 , n-1);
        // return count;
    }


    int f(int i , int pre , int n){
        if(i == n){
            if(prime(i-pre)){
                return 1 ;
            }else{
                return 0 ;
            }            
        }
        if(dp[i][pre] != -1) return dp[i][pre];
        int np = f(i+1 , pre , n);
        int pi = Integer.MIN_VALUE;

        if((prime(i- pre))){
            pi = 1 + f(i+1 , i , n);
        }

        return dp[i][pre] = Math.max(np , pi);
    }

    boolean prime(int i){
        if(i ==0 || i == 2 ) return true;
        if(i == 1) return false ;
        for(int k = 2 ; k*k <= i ; k++){
            if(i % k == 0){
                return false;
            }
        }

        return true;
    }
}
