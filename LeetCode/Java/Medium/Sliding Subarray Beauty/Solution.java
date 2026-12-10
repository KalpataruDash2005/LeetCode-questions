class Solution {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        int[] ans = new int[nums.length - k + 1];
        int[] helper = new int[101];

        for (int i = 0; i < k; i++) {
            int idx = nums[i] + 50;
            helper[idx]++;
        }

        int count = 0;
        for (int j = 0; j < 50; j++) {
            count += helper[j];
            if (count >= x) {
                ans[0] = j - 50;
                break;
            }
        }

        int left = 0;

        for (int right = k; right < nums.length; right++) {
            int add = nums[right];
            helper[add + 50]++;

            while (right - left + 1 > k) {
                int remove = nums[left];
                helper[remove + 50]--;
                left++;
            }

            count = 0;
            for (int i = 0; i < 50; i++) {
                count += helper[i];
                if (count >= x) {
                    ans[left] = i - 50;
                    break;
                }
            }
        }

        return ans;
    }
}
