class Solution {
    int dp[][] ;
    public int maxProfit(int[] prices) {
        dp = new int[prices.length + 1][2];

        for(int [] x : dp){
            Arrays.fill(x , -1);
        }
        return f( 0 , prices , 1 );
    }
    int f(int i , int[] prices , int buy){
        if(i >= prices.length ) return 0 ; 

        if(dp[i][buy]!= -1) return dp[i][buy];
        if(buy== 1){
            int nb = 0+ f(i+1 , prices , buy);
            int b = -prices[i] + f(i+1 , prices , 0);
            return dp[i][buy] = Math.max(b , nb);
        }else{
            int hold = f(i+1 , prices , buy);

            int sold = prices[i] + f(i+1 , prices , 1 );

            return dp[i][buy] = Math.max(hold , sold);
        }
    }

}
