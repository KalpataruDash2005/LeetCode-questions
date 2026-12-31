class Solution {
    public int findCenter(int[][] edges) {
        int[] freq = new int[100001];
        for (int[] edge : edges) {
            for (int num : edge) {
                freq[num]++;
                if (freq[num] > 1) {
                    return num;
                }
            }
        }
        return -1;
    }
}
