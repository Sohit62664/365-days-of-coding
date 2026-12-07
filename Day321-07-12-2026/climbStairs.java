class Solution {
    int dp[] ;
    public int climbStairs(int n) {
        dp= new int[n+1];
        Arrays.fill(dp , -1);
        return f(n);
    }

    int f(int n){
        if(n== 0 ) return 1 ; 
        if(n<0 ) return 0 ; 
        if(dp[n] != -1) return dp[n];
        int climb1 = f(n-1);
        int climb2 = f(n-2);

        return dp[n]= climb1+ climb2;
    }
}
