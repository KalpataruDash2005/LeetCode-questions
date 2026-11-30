class Cashier {
    private final int n;
    private final double discountMultiplier;
    private int customerCount;
    private final int[] priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountMultiplier = (100.0 - discount) / 100.0;
        this.customerCount = 0;
        this.priceMap = new int[201]; // Since 1 <= products[i] <= 200
        
        for (int i = 0; i < products.length; i++) {
            this.priceMap[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        this.customerCount++;
        double total = 0.0;
        
        for (int i = 0; i < product.length; i++) {
            total += (double) this.priceMap[product[i]] * amount[i];
        }
        
        if (this.customerCount % this.n == 0) {
            total *= this.discountMultiplier;
        }
        
        return total;
    }
}
