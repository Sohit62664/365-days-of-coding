class Solution {
    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();

        return f(n-1 , m-1 , s , t);
    }

    int f(int i , int j , String s1 , String s2){
        if(i < 0 ){
            return (j<0) ? 1 : 0 ;
        }
        if(j<0) return 1 ;

        //not matched

        if(s1.charAt(i)!= s2.charAt(j)){
            return f(i-1 , j , s1 , s2);
        }else{
            return f(i-1 , j-1 , s1 , s2) + f(i-1 , j , s1 , s2);
        }


    }
}


class Solution {
    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();

        return f(n-1 , m-1 , s , t);
    }

    int f(int i , int j , String s1 , String s2){
        
        if(j<0) return 1 ;
        if(i<0) return 0 ;

        

        if(s1.charAt(i)== s2.charAt(j)){
            //pick + not pick 
            return f(i-1 , j-1 , s1 , s2) + f(i-1 , j , s1 , s2);
        }else{
            //only not pick 
            return f(i-1 , j , s1 , s2); 
        }


    }
}



//tabulation 
class Solution {
    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();


        int dp[][] = new int [n+1][m+1] ;
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 1;
        }
        for(int i =1 ; i<=n ; i++){
            for(int j = 1 ; j<= m ; j++){

                if(s.charAt(i-1)== t.charAt(j-1)){
                dp[i][j] = dp[i-1][j-1] + dp[i-1][j];
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        return dp[n][m];
        // return f(n-1 , m-1 , s , t);
    }

    int f(int i , int j , String s1 , String s2){
        
        if(j<0) return 1 ;
        if(i<0) return 0 ;

        

        if(s1.charAt(i)== s2.charAt(j)){
            //pick + not pick 
            return f(i-1 , j-1 , s1 , s2) + f(i-1 , j , s1 , s2);
        }else{
            //only not pick 
            return f(i-1 , j , s1 , s2); 
        }


    }
}
