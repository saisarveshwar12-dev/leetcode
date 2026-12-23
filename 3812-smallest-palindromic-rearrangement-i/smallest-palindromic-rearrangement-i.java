class Solution {
    public String smallestPalindrome(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        StringBuilder left = new StringBuilder();
        char oddChar = 0;

        for (int c = 0; c < 26; c++) {
            if ((freq[c] & 1) == 1) {
                oddChar = (char) ('a' + c);
            }
            int half = freq[c] / 2;
            for (int k = 0; k < half; k++) {
                left.append((char) ('a' + c));
            }
        }

        StringBuilder result = new StringBuilder(left);
        if (oddChar != 0) {
            result.append(oddChar);
        }
        result.append(left.reverse());

        return result.toString();
    }
}