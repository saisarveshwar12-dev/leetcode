class Solution {
    public int numDecodings(String s) {
        if (s == null || s.isEmpty() || s.charAt(0) == '0') {
            return 0;
        }

        int prev2 = 1; // ways to decode empty prefix
        int prev1 = 1; // ways to decode s[0..0]

        for (int i = 1; i < s.length(); i++) {
            int current = 0;

            char currChar = s.charAt(i);
            char prevChar = s.charAt(i - 1);

            // Single-digit decode
            if (currChar != '0') {
                current += prev1;
            }

            // Two-digit decode ("10" through "26")
            if (prevChar == '1' || (prevChar == '2' && currChar <= '6')) {
                current += prev2;
            }

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}