import java.util.HashMap;

class Solution {

    HashMap<String, Integer> memo = new HashMap<>();
    public int minPathSum(int[][] grid) {
        return minPathSum1(grid, 0, 0);

    }

    public int minPathSum1(int[][] grid, int m, int n) {

        String s = String.valueOf(m) + "," + String.valueOf(n);

        if (memo.containsKey(s)) return memo.get(s);

        if (m > grid.length - 1 || n > grid[0].length - 1) return Integer.MAX_VALUE / 2;

        if (m == grid.length - 1 && n == grid[0].length - 1) return grid[m][n];

        memo.put(s, Math.min(minPathSum1(grid, m + 1, n) + grid[m][n], minPathSum1(grid, m, n + 1) + grid[m][n]));
        return memo.get(s);
    }

}
