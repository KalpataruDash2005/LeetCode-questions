/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1;
        int right = n;
        int ans = n;

        while (low <= right) {
            int mid = low + (right - low) / 2;
            if (isBadVersion(mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
}