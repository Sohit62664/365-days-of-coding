class Solution {
    int dp [][] ;
    public int lcs(String s1, String s2) {
        // code here
        int n = s1.length() ;
        int m = s2.length() ;
        dp = new int[n+1][m+1];
        
        for(int x []: dp) Arrays.fill(x, -1);
        
        return f(n-1 , m-1 , s1.toCharArray() , s2.toCharArray());
    }
    
    int f(int i , int j , char s1[] , char [] s2 ){
        if(i<0 || j< 0) return 0 ;
         
        if(dp[i][j] != -1) return dp[i][j];
        if(s1[i] == s2[j]){
            return dp[i][j]= 1+ f(i-1 , j-1 , s1 , s2);
        }
        
        return dp[i][j]=  Math.max(f(i-1 , j , s1 , s2) , f(i , j -1 , s1 , s2 ) );
    }
}
