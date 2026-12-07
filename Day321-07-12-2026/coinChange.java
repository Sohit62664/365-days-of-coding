class Solution {
    int dp[][];
    public int coinChange(int[] coins, int amount) {
        dp = new int [coins.length+1][amount+1];
        for(int [] x : dp) Arrays.fill(x, -1);
        int v = f(coins.length - 1, amount, coins);
        return (v >= (int) 1e8) ? -1 : v;
    }

    int f(int i, int amount, int[] coins) {
        if (i < 0) {
            if (amount == 0) {
                return 0;
            } else {
                return Integer.MAX_VALUE;
            }
        }
        if(amount == 0) return 0 ;
        if(amount < 0) return Integer.MAX_VALUE;

        if(dp[i][amount] != -1 ) return dp[i][amount];
        int np = f(i - 1, amount, coins);

        int pi = Integer.MAX_VALUE;

        if (amount >= coins[i]) {
            int res = f(i, amount - coins[i], coins);
            if(res !=Integer.MAX_VALUE){
                pi = 1+ res ;
            }
        }

        return dp[i][amount] = Math.min(np, pi);

    }
}
