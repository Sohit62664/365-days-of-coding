class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            set.add(nums[i]);
        }

        int len = 0;


        for (int x : set) {
            int count = 1 ; 
            int curr  = x ;
            if(!set.contains(curr+1)){
                while(set.contains(curr - 1)){
                    count ++ ;
                    curr--;
                }
            }

            len = Math.max(len , count);
        }

        return len;
    }
}
