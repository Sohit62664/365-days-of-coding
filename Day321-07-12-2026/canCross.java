class Solution {
    public boolean canCross(int[] stones) {
        int n = stones.length ;

        return f( 0 , 0  , stones );
    }

    boolean f(int i , int k , int arr []){
        if(i == arr.length -1) {
            return true ;
        }
        if(i >= arr.length ){
            return false ; 
        }

        boolean pre = false ; 
        boolean curr = false ;
        boolean next  = false ;


        // k-1 jump

        if(k-1 > 0){
            int target = arr[i] + k-1;
            int j ;
            for(j = i ; j < arr.length  && j<= target; j++){
                if(arr[j] == target){
                    pre = f(j , k-1 , arr);
                    break;
                }
            }

            
        }


        
        int target = arr[i] + k;
        int j ;
        for(j = i+1 ; j < arr.length && j<= target ; j++){
            if(arr[j] == target){
                curr = f(j , k , arr);
                break;
            }
        }
        
        
        target = arr[i] + k+1;
        
        for(j = i ; j < arr.length && j<= target ; j++){
            if(arr[j] == target){
                next = f(j , k+1 , arr);
                break;
            }
        }
        
        
        return pre || curr || next;
    }

}







// memoization 
class Solution {
    Boolean dp [][] ; 
    public boolean canCross(int[] stones) {
        int n = stones.length ;
        dp = new Boolean [n+1][n+1];
        return f( 0 , 0  , stones );
    }

    boolean f(int i , int k , int arr []){
        if(i == arr.length -1) {
            return true ;
        }
        if(i >= arr.length ){
            return false ; 
        }

        boolean pre = false ; 
        boolean curr = false ;
        boolean next  = false ;

        if(dp[i][k] != null) return dp[i][k];
        // k-1 jump

        if(k-1 > 0){
            int target = arr[i] + k-1;
            int j ;
            for(j = i ; j < arr.length  && j<= target; j++){
                if(arr[j] == target){
                    pre = f(j , k-1 , arr);
                    break;
                }
            }

            
        }


        
        int target = arr[i] + k;
        int j ;
        for(j = i+1 ; j < arr.length && j<= target ; j++){
            if(arr[j] == target){
                curr = f(j , k , arr);
                break;
            }
        }
        
        
        target = arr[i] + k+1;
        
        for(j = i ; j < arr.length && j<= target ; j++){
            if(arr[j] == target){
                next = f(j , k+1 , arr);
                break;
            }
        }
        
        
        return dp[i][k] = pre || curr || next;
    }

}

