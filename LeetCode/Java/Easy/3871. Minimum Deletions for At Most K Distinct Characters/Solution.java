class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int count = 0;
        int distinct = 0;

        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 0) {
                distinct++;
            }
            freq[s.charAt(i) - 'a']++;
        }

        while (distinct > k) {
            int min = Integer.MAX_VALUE;
            int minIdx = -1;

            for (int i = 0; i < freq.length; i++) {
                if (freq[i] > 0 && freq[i] < min) {
                    min = freq[i];
                    minIdx = i;
                }
            }

            count += min;
            freq[minIdx] = 0;
            distinct--;
        }

        return count;
    }
}
