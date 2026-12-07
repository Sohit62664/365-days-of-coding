class Solution {
    public int lis(int arr[]) {
        // code here
        return f(arr.length-1 , -1 , arr);
    }
    
    int f(int i , int pre , int [] arr){
        if(i<0){
            return 0 ;
        }
        
        int np = f(i-1 , pre , arr);
        
        int pi = Integer.MIN_VALUE ;
        
        if(pre == -1 || arr[pre] > arr[i]){
            int res = f(i-1 , i , arr);
            
            if(res!= Integer.MIN_VALUE){
                pi= 1+ res;
            }
        }
        
        return Math.max(np , pi);
    }
}




//memoization

class Solution {
    int dp [][];
    public int lis(int arr[]) {
        // code here
        
        dp = new int[arr.length+1][arr.length+2];
        for(int [] x : dp) Arrays.fill(x, -1);
        return f(arr.length-1 , -1 , arr);
    }
        
    int f(int i , int pre , int [] arr){
        if(i<0){
            return 0 ;
        }
        
        if(dp[i][pre+1] != -1) return dp[i][pre+1];
        int np = f(i-1 , pre , arr);
        
        int pi = Integer.MIN_VALUE ;
        
        if(pre == -1 || arr[pre] > arr[i]){
            int res = f(i-1 , i , arr);
            
            if(res!= Integer.MIN_VALUE){
                pi= 1+ res;
            }
        }
        
        return dp[i][pre+1] = Math.max(np , pi);
    }
}
