class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();

        helper(candidates, ans, sub, 0, target);
        return ans;
    }

    public void helper(int[] nums, List<List<Integer>> ans, List<Integer> sub, int i, int target) {
        if (target == 0) {
            ans.add(new ArrayList<>(sub));
            return;
        }
        
        if (i == nums.length || target < 0) {
            return;
        }

        sub.add(nums[i]);
        helper(nums, ans, sub, i, target - nums[i]);

        sub.remove(sub.size() - 1);
        helper(nums, ans, sub, i + 1, target);
    }
}
