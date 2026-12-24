import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        if (s == null || s.length() < 4 || s.length() > 12) {
            return result;
        }

        backtrack(s, 0, 0, new StringBuilder(), result);
        return result;
    }

    private void backtrack(String s, int start, int part, StringBuilder current, List<String> result) {
        if (part == 4) {
            if (start == s.length()) {
                result.add(current.substring(0, current.length() - 1));
            }
            return;
        }

        int remainingChars = s.length() - start;
        int remainingParts = 4 - part;
        if (remainingChars < remainingParts || remainingChars > remainingParts * 3) {
            return;
        }

        int prevLen = current.length();
        for (int len = 1; len <= 3 && start + len <= s.length(); len++) {
            if (len > 1 && s.charAt(start) == '0') {
                break;
            }

            int value = Integer.parseInt(s, start, start + len, 10);
            if (value > 255) {
                break;
            }

            current.append(s, start, start + len).append('.');
            backtrack(s, start + len, part + 1, current, result);
            current.setLength(prevLen);
        }
    }
}