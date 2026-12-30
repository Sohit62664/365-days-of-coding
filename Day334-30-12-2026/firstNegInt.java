class Solution {
  static List<Integer> firstNegInt(int arr[], int k) {
    // code here
    Queue<Integer> q = new ArrayDeque<>();

    List<Integer> ans = new ArrayList<>();
    int n = arr.length;

    int l = 0;

    for (int i = 0; i < n; i++) {
      if (arr[i] < 0) {
        q.offer(i);
      }

      while (!q.isEmpty() && !(q.peek() > (i - k))) {
        q.poll();
      }
      if (i - l +1 == k) {
        if (q.isEmpty()) {
          ans.add(0);
        } else {
          ans.add(arr[q.peek()]);
        }
        l++;
      }
    }

    return ans;
  }
}
