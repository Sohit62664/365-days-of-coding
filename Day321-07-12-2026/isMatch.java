class Solution {
    Boolean dp[][] ;
    public boolean isMatch(String s, String p) {
        int n = s.length();
        int m = p.length();
        dp = new Boolean [n+1][m+1];

        
        return f(n-1 , m-1 , s, p);
    }

    boolean f(int i , int j , String s, String p){
        if(j<0 ){
            return i< 0 ;
        }

        if(i < 0){
            // all Should be stars 
            while(j>=0 && p.charAt(j) == '*'){
                j--;
            }
            if(j<0){
                return true ;
            }else{
                return false ;
            }
        }

        if(dp[i][j] != null) return dp [i][j];

        // Matched 

        if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?'){
            return dp[i][j] = f(i-1 , j-1 , s, p);
        }else if(p.charAt(j) == '*'){
            boolean skip = f(i-1 , j , s , p);
            boolean ns = f(i , j-1 , s , p);

            return dp[i][j] = skip || ns;
        }else{
            return false ;
        }



        
    }
}
