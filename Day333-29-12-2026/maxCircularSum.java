class Solution {
    public int maxCircularSum(int arr[]) {
        // code here
        int minsum = arr[0];
        int tsum = arr[0] ; 
        int csum = arr[0] ; 
        
        int cmaxsum = arr[0];
        int maxsum = arr[0];
        
        
        for(int i = 1 ; i < arr.length ; i++){
            csum = Math.min(arr[i] , csum + arr[i]); // continue with the previous or start a new one 
            minsum  =  Math.min(minsum , csum);
            
            cmaxsum = Math.max(arr[i] , arr[i]+ cmaxsum);
            maxsum = Math.max(maxsum , cmaxsum);
            tsum += arr[i];
        }
        
        if(maxsum<0) return maxsum;
        
        int normalsum  =  maxsum ; 
        
        return Math.max(tsum - minsum , normalsum);
    }
}
