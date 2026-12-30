class Solution {
    public int trap(int[] nums) {
        int n = nums.length;
        int j = n-1;

        int water = 0 ;
        int lmax [] = new int[n];
        int rmax [] = new int[n];
        lmax[0] = nums[0];
        rmax[j] = nums[j];
        j--;
        for(int i=1 ; i< n; i++){
            // int j = n-1 - i;
            lmax[i] = Math.max(lmax[i-1] , nums[i]);
            rmax[j] = Math.max(rmax[j+1] , nums[j]);

            j--;
        }

        System.out.println(Arrays.toString(nums));
        System.out.println(Arrays.toString(lmax));
        System.out.println(Arrays.toString(rmax));

        water = 0;
        int i = 0 ;

        for(i = 1 ; i< n; i++ ){
            water = water + Math.min(lmax[i] , rmax[i]) - nums[i];
        }

        return water ;
    }
}
