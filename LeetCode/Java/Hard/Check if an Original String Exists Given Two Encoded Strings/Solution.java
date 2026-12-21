class Solution {
    private static final int OFFSET = 1000;
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        memo = new Boolean[s1.length() + 1][s2.length() + 1][OFFSET * 2 + 1];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        int dIdx = diff + OFFSET;
        if (memo[i][j][dIdx] != null) {
            return memo[i][j][dIdx];
        }

        boolean ans = false;

        if (diff == 0) {
            if (i < n && j < m && !Character.isDigit(s1.charAt(i)) && !Character.isDigit(s2.charAt(j))) {
                if (s1.charAt(i) == s2.charAt(j) && dfs(s1, s2, i + 1, j + 1, 0)) {
                    ans = true;
                }
            }
            if (!ans && i < n && Character.isDigit(s1.charAt(i))) {
                int num = 0;
                for (int p = i; p < n && Character.isDigit(s1.charAt(p)); p++) {
                    num = num * 10 + (s1.charAt(p) - '0');
                    if (dfs(s1, s2, p + 1, j, num)) {
                        ans = true;
                        break;
                    }
                }
            }
            if (!ans && j < m && Character.isDigit(s2.charAt(j))) {
                int num = 0;
                for (int q = j; q < m && Character.isDigit(s2.charAt(q)); q++) {
                    num = num * 10 + (s2.charAt(q) - '0');
                    if (dfs(s1, s2, i, q + 1, -num)) {
                        ans = true;
                        break;
                    }
                }
            }
        } else if (diff > 0) {
            if (j < m) {
                if (!Character.isDigit(s2.charAt(j))) {
                    ans = dfs(s1, s2, i, j + 1, diff - 1);
                } else {
                    int num = 0;
                    for (int q = j; q < m && Character.isDigit(s2.charAt(q)); q++) {
                        num = num * 10 + (s2.charAt(q) - '0');
                        if (dfs(s1, s2, i, q + 1, diff - num)) {
                            ans = true;
                            break;
                        }
                    }
                }
            }
        } else {
            if (i < n) {
                if (!Character.isDigit(s1.charAt(i))) {
                    ans = dfs(s1, s2, i + 1, j, diff + 1);
                } else {
                    int num = 0;
                    for (int p = i; p < n && Character.isDigit(s1.charAt(p)); p++) {
                        num = num * 10 + (s1.charAt(p) - '0');
                        if (dfs(s1, s2, p + 1, j, diff + num)) {
                            ans = true;
                            break;
                        }
                    }
                }
            }
        }

        return memo[i][j][dIdx] = ans;
    }
}
