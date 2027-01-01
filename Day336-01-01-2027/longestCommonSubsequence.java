class Solution {
    int dp[][] ;
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();

        dp = new int [n+1][m+1];
        for(int x [] : dp){
            Arrays.fill(x , -1);
        }
        return f(n-1 , m-1 , text1.toCharArray() , text2.toCharArray());
    }

    int f(int i , int j , char [] t1 , char [] t2){
        if(i < 0 || j < 0) return 0 ;

        // Explore the possibility 

        if(dp[i][j] != -1) return dp[i][j];
        if(t1[i] == t2[j]){
            return  dp[i][j] =  1+ f(i-1 , j-1 , t1 , t2);
        }else{
            return dp[i][j] =  Math.max(f(i-1 , j , t1 , t2) , f(i , j-1 , t1 , t2));
        }
    }
}
