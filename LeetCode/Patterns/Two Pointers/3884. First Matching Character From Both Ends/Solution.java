class Solution {
    public int firstMatchingIndex(String s) {
        char []a = s.toCharArray();
        int n = s.length();
        for(int i = 0 ; i<a.length ; i++){
            if(a[i] == a[n - i - 1]){
                return i;
            }
        }
        return -1;
    }
}