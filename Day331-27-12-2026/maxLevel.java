class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(t>0 && x < 100){
            if(x<70){

                if(fastRate <= t){
                t-=fastRate;
                x++;
                }else{
                    return x;
                }
            }else{
                if(t>= slowRate){
                t-=slowRate;
                x++;
                }else{
                    return x;
                }
            }
        }

        return x;
    }
}
