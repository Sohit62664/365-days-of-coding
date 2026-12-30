class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            set.add(nums[i]);
        }

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            min = Math.min(min, nums[i]);
            max = Math.max(max, nums[i]);
        }

        int len = 0;

        for (int i = min; i <= max; i++) {
            // int val = i ;
            int count = 0;
            while (set.contains(i)) {
                count++;
                i++;
            }
            len = Math.max(len, count);
        }

        return len;
    }
}
