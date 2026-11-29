import java.util.*;

class Solution {

    public void subsetPattern(int[] nums, int i,
                             List<Integer> ans,
                             List<List<Integer>> output) {

        if (i >= nums.length) {
            output.add(new ArrayList<>(ans));
            return;
        }

        // Pick
        ans.add(nums[i]);
        subsetPattern(nums, i + 1, ans, output);

        // Backtrack (undo pick)
        ans.remove(ans.size() - 1);

        // Not Pick
        subsetPattern(nums, i + 1, ans, output);
    }

    public List<List<Integer>> subsets(int[] nums) {
        int i = 0;

        List<Integer> ans = new ArrayList<>();
        List<List<Integer>> output = new ArrayList<>();

        subsetPattern(nums, i, ans, output);

        return output;
    }
}