class Solution {
    public int secondHighest(String s) {
        int[] arr = new int[s.length()];
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                arr[i] = ch - '0';
            } else {
                arr[i] = -1; 
            }
        }
        
        int max = -1;
        int ans = -1;
        
        for (int i = 0; i < s.length(); i++) {
            if (arr[i] > max) {
                ans = max;
                max = arr[i];
            } else if (arr[i] > ans && arr[i] < max) {
                ans = arr[i];
            }
        }
        
        return ans;
    }
}
