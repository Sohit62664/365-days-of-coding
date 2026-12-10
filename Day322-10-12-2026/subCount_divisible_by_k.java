class Solution {
  // Function to count the number of subarrays with a sum that is divisible by K
  public int subCount(int[] arr, int k) {
    // code here
    HashMap<Long, Long> map = new HashMap<>();
    long sum = 0;
    // map, put 0 , -1 ;

    map.put(0L, 1L);

    int count = 0;

    for (int i = 0; i < arr.length; i++) {
      sum += arr[i];
      long rem = ((sum % k) + k) % k;
      if (map.containsKey(rem)) {
        count+=  map.get(rem);
      }

      map.put(rem , map.getOrDefault(rem , 0L)+ 1);
    }
    
    return count;
  }
}
