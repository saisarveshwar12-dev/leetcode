import java.util.*;

class Solution {
    private int i = 0;

    public List<String> braceExpansionII(String expression) {
        i = 0;
        TreeSet<String> resultSet = parseExpr(expression);
        return new ArrayList<>(resultSet);
    }

    // Expr -> Term (',' Term)* (Union)
    private TreeSet<String> parseExpr(String expr) {
        TreeSet<String> res = parseTerm(expr);
        while (i < expr.length() && expr.charAt(i) == ',') {
            i++; // Skip ','
            res.addAll(parseTerm(expr));
        }
        return res;
    }

    // Term -> Factor+ (Concatenation / Cartesian Product)
    private TreeSet<String> parseTerm(String expr) {
        TreeSet<String> res = new TreeSet<>();
        res.add("");

        while (i < expr.length() && expr.charAt(i) != ',' && expr.charAt(i) != '}') {
            TreeSet<String> nextSet = parseFactor(expr);
            res = combine(res, nextSet);
        }
        return res;
    }

    // Factor -> letter | '{' Expr '}'
    private TreeSet<String> parseFactor(String expr) {
        TreeSet<String> res = new TreeSet<>();
        if (expr.charAt(i) == '{') {
            i++; // Skip '{'
            res = parseExpr(expr);
            i++; // Skip '}'
        } else {
            res.add(String.valueOf(expr.charAt(i)));
            i++;
        }
        return res;
    }

    // Helper to compute Cartesian product of two sets
    private TreeSet<String> combine(Set<String> setA, Set<String> setB) {
        TreeSet<String> res = new TreeSet<>();
        for (String a : setA) {
            for (String b : setB) {
                res.add(a + b);
            }
        }
        return res;
    }
}