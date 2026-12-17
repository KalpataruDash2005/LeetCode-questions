class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = Math.min(n, 3);
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);

            if (i + 1 < n) {
                ans = Math.max(ans, left[i] + 1);
            }
            if (i - 1 >= 0) {
                ans = Math.max(ans, right[i] + 1);
            }

            if (i > 0 && i + 1 < n) {
                long span = (long) nums[i + 1] - nums[i - 1];
                if (span % 2 == 0) {
                    long diff = span / 2;
                    int lLen = (i >= 2 && (long) nums[i - 1] - nums[i - 2] == diff) ? left[i - 1] : 1;
                    int rLen = (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == diff) ? right[i + 1] : 1;
                    ans = Math.max(ans, lLen + rLen + 1);
                }
            }
        }

        return ans;
    }
}
