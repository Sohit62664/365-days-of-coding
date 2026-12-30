class Solution {
    public int maxArea(int[] height) {
        int i =0 ; 
        int n = height.length;

        int j = n-1 ;

        int water = 0; 

        while( i <  j){
            int h = Math.min(height[i] , height[j]);
            water = Math.max(water , h * (j-i));

            if(height[i] < height[j]){
                i++;
            }else{
                j--;
            }
        }

        return water ;
    }
}
