class Solution {
    int dp [][];
    public int minDistance(String word1, String word2) {
        int w1 = word1.length();
        int w2 = word2.length();


        dp= new int[w1+1][w2+1];
        for(int i  [] : dp) Arrays.fill(i , -1);

        return f(w1 -1 , w2-1 , word1 , word2);
    }

    int f(int i , int j , String s1 , String s2){
        if(i< 0) return j+1 ;
        if(j < 0 ) return i+1 ;


        if(dp[i][j] != -1) return dp[i][j];

        if(s1.charAt(i) == s2.charAt(j)){
            return f(i-1 , j-1 , s1 , s2);
        }

        int del = 1+ f(i-1 , j , s1 , s2);
        int rep = 1 + f(i - 1 , j-1 , s1 , s2);
        int ins = 1 + f( i , j-1 , s1 , s2);


        return  dp[i][j] = Math.min(del , Math.min(rep , ins));
    }
}
