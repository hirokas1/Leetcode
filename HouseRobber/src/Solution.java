import java.util.HashMap;

class Solution {

    HashMap<Integer, Integer> memo = new HashMap<>();

    public int rob(int[] nums) {
        return rob(nums, nums.length - 1);
    }

    public int rob(int[] nums, int pos) {

        if (memo.containsKey(pos)) return memo.get(pos);

        if (pos < 0) {
            return 0;
        }
        if (pos == 0){
            return nums[0];
        }
        if (pos == 1) {
            return Math.max(nums[0], nums[1]);
        }

        memo.put(pos, Math.max(rob(nums, pos - 2) + nums[pos], rob(nums, pos - 1)));
        return memo.get(pos);

    }
}
