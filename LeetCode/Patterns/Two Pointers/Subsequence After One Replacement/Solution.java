class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (m > n) {
            return false;
        }

        int[] prefix = new int[m];
        int j = 0;
        for (int i = 0; i < m; i++) {
            while (j < n && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < n) {
                prefix[i] = j;
                j++;
            } else {
                prefix[i] = -1;
            }
        }

        if (prefix[m - 1] != -1) {
            return true;
        }

        int[] suffix = new int[m];
        j = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suffix[i] = j;
                j--;
            } else {
                suffix[i] = -1;
            }
        }

        for (int i = 0; i < m; i++) {
            int leftIdx = (i == 0) ? -1 : prefix[i - 1];
            int rightIdx = (i == m - 1) ? n : suffix[i + 1];

            if (i > 0 && leftIdx == -1) {
                continue;
            }
            if (i < m - 1 && rightIdx == -1) {
                continue;
            }

            if (rightIdx - leftIdx >= 2) {
                return true;
            }
        }

        return false;
    }
}
