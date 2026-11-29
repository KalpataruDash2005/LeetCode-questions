class Solution {
    private int[] parent;
    private int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int ru = find(requests[i][0]);
            int rv = find(requests[i][1]);

            if (ru == rv) {
                ans[i] = true;
                continue;
            }

            boolean allowed = true;
            for (int[] res : restrictions) {
                int rx = find(res[0]);
                int ry = find(res[1]);
                if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                union(ru, rv);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) return;

        if (rank[ra] < rank[rb]) {
            int temp = ra;
            ra = rb;
            rb = temp;
        }
        parent[rb] = ra;
        if (rank[ra] == rank[rb]) {
            rank[ra]++;
        }
    }
}
