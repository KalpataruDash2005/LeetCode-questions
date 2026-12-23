class Solution {
    public int[] runningSum(int[] nums) {
        int [] a = new int [nums.length];
        for(int i = 1 ; i<nums.length ; i++ ){
            a[0] = nums[0];
            a[i] = a[i-1] + nums[i];
        }
        return a;
    }
}