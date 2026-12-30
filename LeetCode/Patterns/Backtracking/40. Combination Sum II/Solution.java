class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> lst = new ArrayList<>();
        Arrays.sort(candidates);
        helper(candidates, lst, ans, 0, target);
        return ans;
    }

    public void helper(int[] nums, List<Integer> lst, List<List<Integer>> ans, int start, int num) {
        if (num == 0) {
            ans.add(new ArrayList<>(lst));
            return;
        }
        if (start == nums.length || num < 0) return;

        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) continue;
            if (nums[i] > num) break;

            lst.add(nums[i]);
            helper(nums, lst, ans, i + 1, num - nums[i]);
            lst.remove(lst.size() - 1);
        }
    } 
}
