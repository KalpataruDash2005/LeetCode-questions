class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> list = new ArrayList<>();
        helper(n,0,0,list,"");
        return list;
    }

    public void helper(int n , int opening , int closing , List<String> ans , String str){
        if(str.length() == 2*n){
            ans.add(str);
            return;
        }
        if(opening < n){
     
            helper(n , opening+1 , closing , ans , str+'(');
        }

        if(closing < opening){
            helper(n , opening , closing+1 , ans , str+')');
        }
    }
}