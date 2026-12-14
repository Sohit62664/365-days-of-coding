class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        return f(0, 0, n, d, nums);
    }

    long f(int i, int j, int n, int d, int[] nums) {
        if(i == n){
            return 0 ;
        }

        if(j == n){
            return  f(i + 1 , i + 1 , n, d , nums);
        }

        long ans = f(i , j+1 , n , d , nums );

        if(j-i>= d && digisum(nums[i]) == digisum(nums[j]) ){
            ans++;
        }

        return ans ;
    }
    

    int digisum(int num) {
        int sum = 0;

        while (num != 0) {
            sum += num % 10;
            num /= 10;
        }

        return sum;
    }
}


// nested loops 

class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        int sum [] = new int[n];

        for(int i = 0 ; i< n ; i++ ){
            sum[i] = digisum(nums[i]);
        }
        long ans  =0 ;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (j - i >= d && sum[i] == sum [j]) {
                    ans++;
                }
            }
        }

        return ans ;
    }

    

    int digisum(int num) {
        int sum = 0;

        while (num != 0) {
            
            sum += num % 10;
            num /= 10;
        }

        return sum;
    }
}


class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        // int sum[] = new int[n];
        long ans = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int sum = digisum(nums[i]);
            q.offer(sum);
            if (map.containsKey(sum)) {
                ans += map.get(sum);
            }

            if (q.size() >= d) {
                int t = q.poll();
                map.put(t, map.getOrDefault(t, 0) + 1);

            }

        }

        return ans;
    }

    int digisum(int num) {
        int sum = 0;

        while (num != 0) {
            sum += num % 10;
            num /= 10;
        }

        return sum;
    }
}
