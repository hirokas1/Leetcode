import java.util.HashMap;

class Solution {

    HashMap<String, Integer> memo = new HashMap<>();
    public int uniquePaths(int m, int n) {

        if (memo.containsKey(String.valueOf(m) + "," + String.valueOf(n))) {
            return memo.get(String.valueOf(m) + "," + String.valueOf(n));
        }
        if (m == 0 || n == 0) {
            return 0;
        }
        if (m == 1 && n == 1) {
            return 1;
        }
        String s = String.valueOf(m) + "," + String.valueOf(n);
        memo.put(s, uniquePaths(m - 1, n) + uniquePaths(m, n - 1));
        return memo.get(s);
    }
}
