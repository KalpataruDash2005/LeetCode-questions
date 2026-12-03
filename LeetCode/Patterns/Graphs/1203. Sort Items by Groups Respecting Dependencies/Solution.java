import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }

        int totalGroups = nextGroupId;

        List<List<Integer>> itemAdj = new ArrayList<>(n);
        int[] itemIndeg = new int[n];
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }

        List<Set<Integer>> groupAdj = new ArrayList<>(totalGroups);
        int[] groupIndeg = new int[totalGroups];
        for (int i = 0; i < totalGroups; i++) {
            groupAdj.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int gCurr = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemAdj.get(prev).add(curr);
                itemIndeg[curr]++;

                int gPrev = group[prev];
                if (gPrev != gCurr && groupAdj.get(gPrev).add(gCurr)) {
                    groupIndeg[gCurr]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(n, itemAdj, itemIndeg);
        if (itemOrder.isEmpty()) {
            return new int[0];
        }

        List<Integer> groupOrder = topoSort(totalGroups, groupAdj, groupIndeg);
        if (groupOrder.isEmpty()) {
            return new int[0];
        }

        List<List<Integer>> groupedItems = new ArrayList<>(totalGroups);
        for (int i = 0; i < totalGroups; i++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(int numNodes, List<? extends Collection<Integer>> adj, int[] indeg) {
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < numNodes; i++) {
            if (indeg[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(numNodes);
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--indeg[v] == 0) {
                    q.offer(v);
                }
            }
        }

        return order.size() == numNodes ? order : Collections.emptyList();
    }
}
