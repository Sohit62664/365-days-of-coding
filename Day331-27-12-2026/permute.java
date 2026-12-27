class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        helper(0 , nums);

        return ans;
    }

    void swap(int [] nums , int i , int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp ;
    }

    void helper(int i , int [] nums){
        if(i == nums.length){
            // ArrayList<Integer> ls= new ArrayList(Arrays.asList(nums));
            ArrayList<Integer> ls= new ArrayList();

            for(int x : nums){
                ls.add(x);
            }
            ans.add(ls);
        }

        for(int j = i ;  j < nums.length ; j++){
            swap(nums, i  , j );
            helper(i+1 , nums);
            swap(nums , i , j );
        }
    }
}
