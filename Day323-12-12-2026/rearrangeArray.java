class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        Arrays.sort(nums);

        long sum = 0 ; 
        
        for(int i = 0 ; i < nums.length ; i++){
            sum+= nums[i];
            if(sum == k){
                if(i!= nums.length-1 && nums[i] != nums[nums.length-1]){
                    int temp = nums[i];
                    nums[i] = nums[nums.length - 1];
                    nums[nums.length - 1] = temp;
                }else if(nums[i] == nums[nums.length-1]){
                    int temp = nums[0];
                    nums[0] = nums[nums.length - 1];
                    nums[nums.length - 1] = temp;
                }
            }
        }
        long temp = 0 ;

        for(int i =0 ; i< nums.length ; i++){
            temp+= nums[i];
            if(temp == k) return new int []{};
        }

        

        return nums;
    }
}
