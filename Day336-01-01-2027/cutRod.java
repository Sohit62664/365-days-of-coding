class Solution {
     int dp [][] ;
    public int cutRod(int[] price) {
        // code here
        int n = price.length;
        //try all possible ways 
        
        dp = new int [n+1][n+1];
         for(int x [] : dp) Arrays.fill(x , -1 );
        return f(n-1 , price , 0);
    }
    
    int f(int i , int [] price , int l){
        // if(i < 0 ) return Integer.MAX_VALUE ; 
        if(i < 0 ) return 0 ; 
        
        if(dp[i][l] != -1) return dp[i][l];
        int nt= f(i-1 , price , l+1);
        
        // int t = ;
        int t =  price[l] + f(i-1 , price , 0);
        
        return dp[i][l] = Math.max(nt , t);
    }
}
