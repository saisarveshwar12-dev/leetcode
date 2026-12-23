class Solution {
    public int[] validSequence(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        // suffixMatch[i] = length of longest suffix of word2 matched as a subsequence of word1[i..n-1]
        int[] suffixMatch = new int[n + 1];
        int j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            if (j >= 0 && word1.charAt(i) == word2.charAt(j)) {
                j--;
            }
            suffixMatch[i] = m - 1 - j;
        }

        int[] ans = new int[m];
        boolean usedMismatch = false;
        int idx = 0; // current index in word2
        int i = 0;   // current index in word1

        while (idx < m) {
            if (i >= n) {
                return new int[0];
            }

            int remainingAfter = m - idx - 1;
            boolean canFinishFree = (remainingAfter == 0) || (i + 1 <= n && suffixMatch[i + 1] >= remainingAfter);

            if (word1.charAt(i) == word2.charAt(idx)) {
                ans[idx++] = i;
                i++;
            } else if (!usedMismatch && canFinishFree) {
                usedMismatch = true;
                ans[idx++] = i;
                i++;
            } else {
                i++;
            }
        }

        return ans;
    }
}