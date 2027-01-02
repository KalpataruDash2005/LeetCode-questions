class Solution {
    List<List<String>> ans = new ArrayList<>();

    public void helper(int n, int r, char[][] mat) {
        if (r == n) {
            List<String> list = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                list.add(new String(mat[i]));
            }
            ans.add(list);
            return;
        }

        for (int c = 0; c < n; c++) {
            if (mat[r][c] == '.') {
                mat[r][c] = 'Q';
                if (isSafe(n, r, c, mat)) {
                    helper(n, r + 1, mat);
                }
                mat[r][c] = '.';
            }
        }
    }

    boolean isSafe(int n, int r, int c, char[][] mat) {
        for (int i = 0; i < r; i++) {
            if (mat[i][c] == 'Q') {
                return false;
            }
        }
        for (int i = r - 1, j = c - 1; i >= 0 && j >= 0; i--, j--) {
            if (mat[i][j] == 'Q') {
                return false;
            }
        }
        for (int i = r - 1, j = c + 1; i >= 0 && j < n; i--, j++) {
            if (mat[i][j] == 'Q') {
                return false;
            }
        }
        return true;
    }

    public List<List<String>> solveNQueens(int n) {
        char[][] mat = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(mat[i], '.');
        }
        helper(n, 0, mat);
        return ans;
    }
}
