class Solution {
    public long countSubarrays(int[] nums) {
        ArrayList<long []> prev = new ArrayList<>();
        long ans = 0 ; 

        for(int num : nums){
            ArrayList<long []> curr = new ArrayList<>();
            curr.add(new long[] {num , num , 1 });
            for(long [] p : prev){
                long and = p[0] & num ;
                long gcd = gcd(p[1] , num) ;

                int size = curr.size();

                if(curr.get(size-1)[0] == and && curr.get(size-1)[1] == gcd ){
                    curr.get(size-1)[2] +=p[2];
                }else{
                    curr.add(new long[] {and , gcd , p[2]});
                }
            }
            for(long [] p : curr){
                if(p[0] == p[1]){
                    ans+= p[2];
                }
            }
            prev = curr;
        }

        return ans ;
    }

    long gcd(long a ,long b){
        while(b != 0 ){
            // b = b% a ;
            long temp = b ;
            b= a% b;
            a = temp ;
        }

        return a;
    }
}
