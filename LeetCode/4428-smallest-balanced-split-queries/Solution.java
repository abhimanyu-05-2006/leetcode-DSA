class Solution {
    public int[] balancedSplits(String s, String[] queries) {
        int n = s.length();
        int[] prefMask = new int[n - 1];
        int[] suffMask = new int[n - 1];

        // Build prefix bitmasks for s[0..i]
        int mask = 0;
        for (int i = 0; i < n - 1; i++) {
            mask |= (1 << (s.charAt(i) - 'a'));
            prefMask[i] = mask;
        }

        // Build suffix bitmasks for s[i + 1..n - 1]
        mask = 0;
        for (int i = n - 2; i >= 0; i--) {
            mask |= (1 << (s.charAt(i + 1) - 'a'));
            suffMask[i] = mask;
        }

        int qLen = queries.length;
        int[] ans = new int[qLen];

        for (int j = 0; j < qLen; j++) {
            int c = queries[j].charAt(0) - 'a';
            int d = queries[j].charAt(1) - 'a';

            // Bitmask with 1s from bit c to bit d inclusive
            int rangeMask = ((1 << (d + 1)) - 1) ^ ((1 << c) - 1);

            int low = 0, high = n - 2;
            int found = -1;

            // Binary search for the smallest i where leftCount >= rightCount
            while (low <= high) {
                int mid = low + (high - low) / 2;
                int leftCount = Integer.bitCount(prefMask[mid] & rangeMask);
                int rightCount = Integer.bitCount(suffMask[mid] & rangeMask);

                if (leftCount >= rightCount) {
                    if (leftCount == rightCount) {
                        found = mid;
                    }
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            ans[j] = found;
        }

        return ans;
    }
}
