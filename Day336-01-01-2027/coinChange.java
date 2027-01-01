class Solution {
    int dp[][] ;
    public int coinChange(int[] coins, int amount) {
        int n = coins.length ;

        dp= new int [n+1][amount+1];

        for(int [] x : dp){
            Arrays.fill(x, -1);
        }
        int ans = f(n-1 , coins , amount);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    int f(int i , int [] coins , int amount ){
        if(i < 0) return  Integer.MAX_VALUE ; 
        if(amount == 0) return 0 ;

        // System.out.println(i);
        if(dp[i][amount] != -1) return dp[i][amount];
        int np = 0 + f(i-1 , coins , amount);
        int pi = Integer.MAX_VALUE ;

        if(amount >= coins[i]){
            int res = f(i , coins , amount - coins[i]);
            if(res!= Integer.MAX_VALUE){
                pi = 1+ res ;
            }
        }

        // System.out.println(pi + " " + np);
        return dp[i][amount] = Math.min(pi , np);
    }
}
