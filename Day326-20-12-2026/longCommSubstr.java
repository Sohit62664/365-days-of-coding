class Solution {
    int count ;
    int max ;
    public int longCommSubstr(String s1, String s2) {
        // code here
        int i = s1.length() - 1;
        int j = s2.length() - 1;
        count = 0;
        max = 0 ;
        
        f( i , j , s1 , s2);
        return max ;
    }
    
    int f(int i , int j , String s1 , String s2){
        if(i < 0 || j< 0) return 0 ;
        
        if(s1.charAt(i) == s2.charAt(j)){
            count += 1 ;
            f(i-1 , j-1 , s1 , s2);
            max = Math.max(max , count);
            count--;
        }else{
            int temp = count ;
            count = 0 ;
            f(i-1 , j , s1 , s2);
            count = 0 ;
            f(i , j-1 , s1 , s2);
            count = temp ;
        }
        
        return count ;
        
        
        
    }
}



// memoization 

class Solution {
  int max;
  int dp[][];
  public int longCommSubstr(String s1, String s2) {
    // code here
    int i = s1.length() - 1;
    int j = s2.length() - 1;

    dp = new int[i + 2][j + 2];

    for (int row[] : dp) {
      Arrays.fill(row, -1);
    }

    max = 0;
    f(i, j, s1.toCharArray(), s2.toCharArray());
    
    
    
    return max;
  }

  int f(int i, int j, char[] s1, char[] s2) {
    if (i < 0 || j < 0)
      return 0;

    if (dp[i][j] != -1) {
      return dp[i][j];
    }
    
    if (s1[i] == s2[j]) {
      dp [i][j] = 1 +  f(i - 1, j - 1, s1, s2);
    }else{
        dp[i][j] = 0 ;
    }
    
    f(i - 1, j, s1, s2);
    f(i, j - 1, s1, s2);
    
    
    max = Math.max(max , dp[i][j]);
    // System.out.println(max);
    return dp[i][j];
  }
}
