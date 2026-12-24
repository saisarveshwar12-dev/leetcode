class Solution {
    public int countDigitOne(int n) {
        if (n <= 0) {
            return 0;
        }

        long count = 0;
        long nLong = n;

        for (long place = 1; place <= nLong; place *= 10) {
            long high = nLong / (place * 10);
            long curr = (nLong / place) % 10;
            long low = nLong % place;

            if (curr == 0) {
                count += high * place;
            } else if (curr == 1) {
                count += high * place + low + 1;
            } else {
                count += (high + 1) * place;
            }
        }

        return (int) count;
    }
}