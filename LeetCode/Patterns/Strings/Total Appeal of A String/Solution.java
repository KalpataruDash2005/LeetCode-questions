import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long totalAppeal = 0;
        
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        
        for (int i = 0; i < n; i++) {
            int charIdx = s.charAt(i) - 'a';
            
            long leftChoices = i - lastSeen[charIdx];
            long rightChoices = n - i;
            
            totalAppeal += leftChoices * rightChoices;
            
            lastSeen[charIdx] = i;
        }
        
        return totalAppeal;
    }
}
