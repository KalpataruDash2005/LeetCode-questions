import java.util.Arrays;

class Solution {
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int low = 1;
        int high = position[position.length - 1] - position[0];
        return binarySearch(position, m, low, high, 1);
    }

    private int binarySearch(int[] position, int m, int low, int high, int ans) {
        if (low > high) {
            return ans;
        }

        int mid = low + (high - low) / 2;

        if (canPlace(position, m, mid, 1, position[0], 1)) {
            return binarySearch(position, m, mid + 1, high, mid);
        } else {
            return binarySearch(position, m, low, mid - 1, ans);
        }
    }

    private boolean canPlace(int[] position, int m, int minForce, int index, int lastPos, int placedCount) {
        if (placedCount == m) {
            return true;
        }
        if (index == position.length) {
            return false;
        }

        if (position[index] - lastPos >= minForce) {
            return canPlace(position, m, minForce, index + 1, position[index], placedCount + 1);
        } else {
            return canPlace(position, m, minForce, index + 1, lastPos, placedCount);
        }
    }
}
