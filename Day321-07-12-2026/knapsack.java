class Solution {
    int dp [][] ;
    public int knapsack(int W, int val[], int wt[]) {
        // code here
        dp = new int[val.length+1][W+1];
        
        for(int x [] : dp) Arrays.fill(x , -1 );
        return f(val.length-1 , W , val , wt);
    }
    
    int f(int i , int W , int [] val , int wt []){
        if(i<0){
            return  0 ; 
        }
        
        if(dp[i][W]!= -1) return dp[i][W];
        int np = f(i-1 , W , val , wt);
        int pi = Integer.MIN_VALUE;
        
        if(W>= wt[i]){
            pi = val[i] + f(i-1 , W - wt[i] , val , wt);
        }
        
        
        return  dp[i][W] = Math.max(np , pi) ; 
    }
}
