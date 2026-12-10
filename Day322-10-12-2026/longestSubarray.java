class Solution {
    public int longestSubarray(int[] arr, int k) {
        // code here
        // HashMap , prefix sum 
        
        HashMap<Integer , Integer> map = new HashMap<>();
        int sum = 0 ; 
        // map, put 0 , -1 ;
        
        map.put(0 , -1);
        
        int len = 0 ; 
        
        for(int i =0  ;i < arr.length ; i++){
            sum += arr[i];
            if(map.containsKey(sum - k)){
                len = Math.max(len , i - map.get(sum-k) );
            }
            
            map.putIfAbsent(sum , i); // this is getting updated each and every time if we have the 0 elment and some stays same 
        }
        
        return len ;
    }
}
