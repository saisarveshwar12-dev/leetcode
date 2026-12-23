import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long totalAppeal = 0;
        long currAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            currAppeal += i - lastSeen[c];
            totalAppeal += currAppeal;
            lastSeen[c] = i;
        }

        return totalAppeal;
    }
}