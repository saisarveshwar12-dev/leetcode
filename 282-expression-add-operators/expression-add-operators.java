import java.util.*;

class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();
        if (num == null || num.length() == 0) {
            return result;
        }
        backtrack(num, target, 0, 0L, 0L, new StringBuilder(), result);
        return result;
    }

    private void backtrack(
            String num,
            int target,
            int pos,
            long evalVal,
            long prevOperand,
            StringBuilder expr,
            List<String> result) {
        if (pos == num.length()) {
            if (evalVal == target) {
                result.add(expr.toString());
            }
            return;
        }

        long currentVal = 0L;
        int lenBefore = expr.length();

        for (int i = pos; i < num.length(); i++) {
            // Disallow leading zeros for multi-digit operands
            if (i > pos && num.charAt(pos) == '0') {
                break;
            }

            currentVal = currentVal * 10L + (num.charAt(i) - '0');

            if (pos == 0) {
                expr.append(currentVal);
                backtrack(num, target, i + 1, currentVal, currentVal, expr, result);
                expr.setLength(lenBefore);
            } else {
                // '+'
                expr.append('+').append(currentVal);
                backtrack(num, target, i + 1, evalVal + currentVal, currentVal, expr, result);
                expr.setLength(lenBefore);

                // '-'
                expr.append('-').append(currentVal);
                backtrack(num, target, i + 1, evalVal - currentVal, -currentVal, expr, result);
                expr.setLength(lenBefore);

                // '*'
                expr.append('*').append(currentVal);
                long newEval = (evalVal - prevOperand) + (prevOperand * currentVal);
                backtrack(num, target, i + 1, newEval, prevOperand * currentVal, expr, result);
                expr.setLength(lenBefore);
            }
        }
    }
}