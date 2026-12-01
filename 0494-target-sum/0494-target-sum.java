class Solution {
    public int targetSum(int[] nums, int target, int sum, int i) {

        
        if (i >= nums.length) {
            if (sum == target) {
                return 1;
            }
            return 0;
        }

        int includeAns = targetSum(nums, target, sum + nums[i], i + 1);

        int excludeAns = targetSum(nums, target, sum - nums[i], i + 1);

        
        return includeAns + excludeAns;
    }

    public int findTargetSumWays(int[] nums, int target) {
        return targetSum(nums, target, 0, 0);
    }
}