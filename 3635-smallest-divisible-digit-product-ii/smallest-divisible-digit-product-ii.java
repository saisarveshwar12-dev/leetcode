import java.util.Arrays;

class Solution {
    private static final int[] PRIMES = {2, 3, 5, 7};
    private static final int[][] DIGIT_FACTORS = {
        {},               // 0 (unused)
        {0, 0, 0, 0},     // 1
        {1, 0, 0, 0},     // 2
        {0, 1, 0, 0},     // 3
        {2, 0, 0, 0},     // 4
        {0, 0, 1, 0},     // 5
        {1, 1, 0, 0},     // 6
        {0, 0, 0, 1},     // 7
        {3, 0, 0, 0},     // 8
        {0, 2, 0, 0}      // 9
    };

    public String smallestNumber(String num, long t) {
        int[] target = new int[4];
        long remT = t;
        for (int i = 0; i < 4; i++) {
            while (remT > 0 && remT % PRIMES[i] == 0) {
                target[i]++;
                remT /= PRIMES[i];
            }
        }
        if (remT != 1) {
            return "-1";
        }

        int n = num.length();
        int[][] prefNeed = new int[n + 1][4];
        System.arraycopy(target, 0, prefNeed[0], 0, 4);

        int firstZero = n;
        for (int i = 0; i < n; i++) {
            char ch = num.charAt(i);
            if (ch == '0') {
                firstZero = i;
                break;
            }
            int d = ch - '0';
            for (int p = 0; p < 4; p++) {
                prefNeed[i + 1][p] = Math.max(0, prefNeed[i][p] - DIGIT_FACTORS[d][p]);
            }
        }

        // Case 1: num itself is already zero-free and divisible by t
        if (firstZero == n && isZero(prefNeed[n])) {
            return num;
        }

        // Case 2: Try changing at `pos` from min(firstZero, n - 1) down to 0
        // Keep `ans >= num`: at `firstZero` we must replace '0' with 1..9;
        // at any earlier index we must strictly increase num[pos] so ans > num.
        int start = Math.min(firstZero, n - 1);
        for (int pos = start; pos >= 0; pos--) {
            int[] need = prefNeed[pos];
            int remAfter = n - 1 - pos;
            int minDigit = (num.charAt(pos) == '0')
                ? 1
                : (num.charAt(pos) - '0') + (pos < firstZero ? 1 : 0);

            for (int d = minDigit; d <= 9; d++) {
                int[] nextNeed = subtract(need, DIGIT_FACTORS[d]);
                if (canFit(nextNeed, remAfter)) {
                    char[] ans = num.toCharArray();
                    ans[pos] = (char) ('0' + d);
                    fillGreedy(ans, pos + 1, nextNeed);
                    return new String(ans);
                }
            }
        }

        // Case 3: Minimum length strictly greater than n
        int len = n + 1;
        while (!canFit(target, len)) {
            len++;
        }
        char[] ans = new char[len];
        fillGreedy(ans, 0, target);
        return new String(ans);
    }

    private int[] subtract(int[] need, int[] df) {
        int[] res = new int[4];
        for (int i = 0; i < 4; i++) {
            res[i] = Math.max(0, need[i] - df[i]);
        }
        return res;
    }

    private boolean isZero(int[] arr) {
        return arr[0] == 0 && arr[1] == 0 && arr[2] == 0 && arr[3] == 0;
    }

    // Exact minimum digits required to cover prime exponents `need`
    private int minDigitsNeeded(int[] need) {
        int c2 = need[0];
        int c3 = need[1];
        int c5 = need[2];
        int c7 = need[3];

        int digits = c5 + c7;
        digits += c3 / 2;
        c3 %= 2;
        digits += c2 / 3;
        c2 %= 3;

        if (c2 == 2 && c3 == 1) {
            digits += 2;
        } else if (c2 == 1 && c3 == 1) {
            digits += 1;
        } else {
            if (c2 > 0) digits += 1;
            if (c3 > 0) digits += 1;
        }
        return digits;
    }

    private boolean canFit(int[] need, int slots) {
        return minDigitsNeeded(need) <= slots;
    }

    // Fills ans[idx..end) with the lexicographically smallest digits covering `need`
    private void fillGreedy(char[] ans, int idx, int[] need) {
        int[] cur = need.clone();
        for (int i = idx; i < ans.length; i++) {
            int remAfter = ans.length - 1 - i;
            for (int d = 1; d <= 9; d++) {
                int[] next = subtract(cur, DIGIT_FACTORS[d]);
                if (canFit(next, remAfter)) {
                    ans[i] = (char) ('0' + d);
                    cur = next;
                    break;
                }
            }
        }
    }
}