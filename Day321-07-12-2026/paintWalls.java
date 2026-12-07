class Solution {
    long dp[][] ;
    public int paintWalls(int[] cost, int[] time) {
        int n = cost.length;
        dp = new long[n+1][n+1];
        for(long x [] : dp) Arrays.fill(x , -1);
        return  (int)f(n-1 , n , cost , time , n);
    }

    long f(int i , int walls , int [] cost , int [] time ,int  n){
        if(walls <= 0 ) return 0 ; 
        if(i< 0) return Integer.MAX_VALUE;
        if(dp[i][walls] != -1) return dp[i][walls];

        long np = f(i-1 , walls , cost , time , n);
        // System.out.println(t);        
        long pi = cost[i] + f(i-1 , walls -1- time[i], cost , time , n) ;
        return dp[i][walls] =  Math.min(np , pi);
    }
}
