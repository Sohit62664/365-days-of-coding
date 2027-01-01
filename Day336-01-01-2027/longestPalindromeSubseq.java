class Solution {
    int dp[][];

    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        dp = new int[n + 1][n + 1];

        String s2 = new String(s);
        char[] ch2 = s2.toCharArray();
        int i = 0 , j = n-1;
        while (i < j) {
            char temp = ch2[i];
            ch2[i] = ch2[j];
            ch2[j] = temp;

            i++;
            j--;
        }

        for(int [] x : dp){
            Arrays.fill(x , -1 );
        }
        return lcs(n - 1, n - 1, s.toCharArray(), ch2);
    }

    int lcs(int i, int j, char s1[], char s2[]) {

        if (i < 0 || j < 0)
            return 0;

        if (dp[i][j] != -1)
            return dp[i][j];

        if (s1[i] == s2[j]) {
            return dp[i][j] = 1 + lcs(i - 1, j - 1, s1, s2);
        } else {
            return dp[i][j] = Math.max(lcs(i - 1, j, s1, s2), lcs(i, j - 1, s1, s2));
        }
    }
}
