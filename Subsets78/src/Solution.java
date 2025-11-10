import java.util.ArrayList;
import java.util.List;

class Solution {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> answer = new ArrayList<>();
        int total = 1 << nums.length;
        for (int mask = 0; mask < total; mask++) {
            List<Integer> helpSet = new ArrayList<>();
            for (int i = 0, len = nums.length; i < len; i++) {
                if((mask & (1<<i)) != 0) {
                    helpSet.add(nums[i]);
                }
            }
            answer.add(helpSet);
        }
        return answer;
    }
}