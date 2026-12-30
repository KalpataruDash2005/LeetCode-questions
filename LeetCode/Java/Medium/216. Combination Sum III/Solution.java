class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr=new ArrayList<>();

        Helper(1, k, n, curr, ans);
        return ans;
    }
    void Helper(int start, int k, int n, List<Integer> curr, List<List<Integer>> ans) {
        if (curr.size() == k) {
            if (n == 0) {
                ans.add(new ArrayList<>(curr));
            }
            return;
        }

        for (int i = start; i < 10; i++) {
            if (i > n) break;

            curr.add(i);
            Helper(i + 1, k, n - i, curr, ans);
            curr.remove(curr.size() - 1);
        }
    }
}