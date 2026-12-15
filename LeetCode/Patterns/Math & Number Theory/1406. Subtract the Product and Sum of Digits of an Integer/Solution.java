class Solution {
    int sum = 0;
    int product = 1;

    public int subtractProductAndSum(int n) {
        if (n == 0) {
            return product - sum;
        }
        int num = n % 10;
        sum += num;
        product *= num;
        return subtractProductAndSum(n / 10);
    }
}
