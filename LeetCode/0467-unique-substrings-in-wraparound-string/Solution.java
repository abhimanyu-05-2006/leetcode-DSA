class Solution {
    public int findSubstringInWraproundString(String s) {
        int[] maxLen = new int[26];
        int curLen = 0;

        for (int i = 0; i < s.length(); i++) {
            if (i > 0 && (s.charAt(i) - s.charAt(i - 1) + 26) % 26 == 1) {
                curLen++;
            } else {
                curLen = 1;
            }

            int idx = s.charAt(i) - 'a';
            maxLen[idx] = Math.max(maxLen[idx], curLen);
        }

        int total = 0;
        for (int len : maxLen) {
            total += len;
        }
        return total;
    }
}
