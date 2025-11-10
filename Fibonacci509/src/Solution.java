import java.util.HashMap;

class Solution {

    HashMap<Integer, Integer> memo = new HashMap<>();

    public int fib(int n) {

        if (memo.containsKey(n)) return memo.get(n);
        if(n == 0) return 0;
        if(n == 1) return 1;
        memo.put(n, fib(n-1) + fib(n-2));
        return memo.get(n);
    }

}
