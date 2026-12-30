class Pair{
    int num , freq ;
    Pair(int num , int freq){
        this.num = num ;
        this.freq = freq ;
    }
}

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer , Integer> freq = new HashMap<>();

        for(int i =0 ; i< nums.length ; i++){
            freq.put(nums[i] , freq.getOrDefault(nums[i] , 0) + 1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> {
            return Integer.compare(freq.get(b.num) , freq.get(a.num) );
        });

        for(int key : freq.keySet()){
            pq.offer(new Pair(key , freq.get(key)));
        }

        int ans [] = new int[k];
        int i =0 ; 
        while(k>0){
            Pair p = pq.poll();
            ans[i++]= p.num ;
            k--;
        }

        return ans;
    }
}
