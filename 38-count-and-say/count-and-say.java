class Solution {
    public String countAndSay(int n) {
        String current = "1";

        for (int step = 1; step < n; step++) {
            StringBuilder next = new StringBuilder();
            int len = current.length();

            for (int i = 0; i < len; i++) {
                int count = 1;
                while (i + 1 < len && current.charAt(i) == current.charAt(i + 1)) {
                    count++;
                    i++;
                }
                next.append(count).append(current.charAt(i));
            }

            current = next.toString();
        }

        return current;
    }
}