class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        ArrayList<Integer> ans = new ArrayList<>();

        ArrayDeque<Integer> q = new ArrayDeque<>();

        // int left =0 ;
        
        for(int i=0 ; i< k ; i++){
            while(!q.isEmpty() && nums[i] >= nums[q.peekLast()]   ){ // the current is greter thn the prev so we no longer required the previous indexes so why not remve them

                q.removeLast();
            }
            q.offerLast(i);
        }

        ans.add(nums[q.peekFirst()]);

        for(int i = k ; i< nums.length ; i++ ){
            while(!q.isEmpty() && q.peekFirst()== i-k){
                q.removeFirst();
            }

            while(!q.isEmpty() && nums[i] >= nums[q.peekLast()]){
                q.removeLast();
            }

            q.offerLast(i);
            ans.add(nums[q.peekFirst()]);
        }

        // return ans ;
        int result [] = new int [ans.size()];
        int i =0 ; 
        for(int x : ans){
            result[i++] = x;
        }

        return result;
    }
}
