class Solution {
    public String smallestPalindrome(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        for (int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int[] half = new int[26];
        int halfLen = n / 2;
        char oddChar = 0;
        for (int c = 0; c < 26; c++) {
            if ((freq[c] & 1) == 1) {
                oddChar = (char) ('a' + c);
            }
            half[c] = freq[c] / 2;
        }

        long cap = (long) k + 1;
        if (countPerms(half, halfLen, cap) < k) {
            return "";
        }

        StringBuilder left = new StringBuilder(halfLen);
        long remK = k;

        for (int pos = 0; pos < halfLen; pos++) {
            int remLen = halfLen - 1 - pos;
            boolean placed = false;

            for (int c = 0; c < 26; c++) {
                if (half[c] == 0) {
                    continue;
                }
                half[c]--;
                long ways = countPerms(half, remLen, cap);
                if (ways >= remK) {
                    left.append((char) ('a' + c));
                    placed = true;
                    break;
                } else {
                    remK -= ways;
                    half[c]++;
                }
            }

            if (!placed) {
                return "";
            }
        }

        StringBuilder ans = new StringBuilder(n);
        ans.append(left);
        if (oddChar != 0) {
            ans.append(oddChar);
        }
        ans.append(left.reverse());
        return ans.toString();
    }

    // Computes multinomial(remLen; half[0..25]) capped at `cap`
    private long countPerms(int[] half, int remLen, long cap) {
        long res = 1;
        int[] counts = half.clone();

        // Multiply numerator terms 1..remLen and greedily divide out factorials
        // Using exact GCD reduction keeps intermediate values small and overflow-safe
        int num = 1;
        // Precompute non-unit denominator factors
        int[] den = new int[remLen + 1];
        for (int c = 0; c < 26; c++) {
            for (int v = 2; v <= half[c]; v++) {
                den[v]++;
            }
        }

        // Factor-by-factor multiplicative formula: C(n, k) style over all chars
        int used = 0;
        res = 1;
        for (int c = 0; c < 26; c++) {
            int cnt = counts[c];
            if (cnt == 0) {
                continue;
            }
            used += cnt;
            // Multiply by C(used, cnt) capped at cap
            long comb = nCrCapped(used, cnt, cap);
            res = mulCapped(res, comb, cap);
            if (res >= cap) {
                return cap;
            }
        }
        return res;
    }

    private long nCrCapped(int n, int r, long cap) {
        r = Math.min(r, n - r);
        long res = 1;
        for (int i = 1; i <= r; i++) {
            long num = n - r + i;
            long g = gcd(res, i);
            res /= g;
            long step = (num / (i / g));
            res = mulCapped(res, step, cap);
            if (res >= cap) {
                return cap;
            }
        }
        return res;
    }

    private long mulCapped(long a, long b, long cap) {
        if (a == 0 || b == 0) {
            return 0;
        }
        if (a >= (cap + b - 1) / b) {
            return cap;
        }
        return Math.min(cap, a * b);
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}