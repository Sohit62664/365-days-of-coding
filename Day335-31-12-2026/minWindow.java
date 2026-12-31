class Solution {
    public String minWindow(String s, String t) {

        int[] freq = new int[128];
        int[] window = new int[128];

        for (char ch : t.toCharArray()) {
            freq[ch]++;
        }

        int i = 0;
        int mini = -1;
        int minLen = Integer.MAX_VALUE;

        for (int j = 0; j < s.length(); j++) {

            window[s.charAt(j)]++;

            while (isValid(freq, window)) {

                if (j - i + 1 < minLen) {
                    minLen = j - i + 1;
                    mini = i;
                }

                window[s.charAt(i)]--;
                i++;
            }
        }

        return mini == -1 ? "" : s.substring(mini, mini + minLen);
    }

    private boolean isValid(int[] freq, int[] window) {

        for (int k = 0; k < 128; k++) {
            if (window[k] < freq[k]) {
                return false;
            }
        }

        return true;
    }
}
