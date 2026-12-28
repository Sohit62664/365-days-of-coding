class Solution {
    int dp[][][];

    public int maxProfit(int[] prices) {
        dp = new int[prices.length + 1][2][3];

        for (int[][] y : dp) {
            for (int[] x : y) {
                Arrays.fill(x, -1);
            }
        }
        return f(0, prices, 1, 0);
    }

    int f(int i, int[] prices, int buy, int tx) {
        if (i >= prices.length || tx >= 2)
            return 0;

        if(dp[i][buy][tx]!= -1) return dp[i][buy][tx];
        if (buy == 1) {
            int nb = 0 + f(i + 1, prices, buy, tx);
            int b = -prices[i] + f(i + 1, prices, 0, tx);
            return dp[i][buy][tx]= Math.max(b, nb);
        } else {
            int hold = f(i + 1, prices, buy, tx);

            int sold = prices[i] + f(i + 1, prices, 1, tx + 1);

            return dp[i][buy][tx] = Math.max(hold, sold);
        }
    }
}
