class Solution {
    int dp[][] ;
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        dp = new int[n+1][2];
        for(int x []: dp){
            Arrays.fill(x , -1);
        }
         
        return f(0 , prices , fee , 1);
    }

    int f(int i , int[] prices , int fee , int buy){
        if(i== prices.length) return 0;
        if(dp[i][buy] != -1) return dp[i][buy];
        if(buy == 1 ){
            return dp[i][buy] = Math.max(0+ f(i+1 , prices , fee , buy) , -prices[i] + f(i+1 , prices, fee , 0));
        }else{
            //hold or sold case 
            return dp[i][buy] = Math.max(0+ f(i+1 , prices , fee , buy) , prices[i]-fee + f(i+1 , prices , fee , 1));
        }
    }
}
