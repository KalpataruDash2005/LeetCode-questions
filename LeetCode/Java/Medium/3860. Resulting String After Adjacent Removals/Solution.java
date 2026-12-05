class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        
        for (char ch : s.toCharArray()) {
            int len = stack.length();
            if (len > 0 && isConsecutive(stack.charAt(len - 1), ch)) {
                stack.deleteCharAt(len - 1);
            } else {
                stack.append(ch);
            }
        }
        
        return stack.toString();
    }
    
    private boolean isConsecutive(char c1, char c2) {
        int diff = Math.abs(c1 - c2);
        return diff == 1 || diff == 25;
    }
}
