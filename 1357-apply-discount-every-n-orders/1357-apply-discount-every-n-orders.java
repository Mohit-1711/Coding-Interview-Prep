class Cashier {
    int n;
    int discount;
    Map<Integer, Double> map = new HashMap<>();
    int count = 0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        for(int i =0;i<products.length;i++){
            map.put(products[i],(double)prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count+=1;

        double bill =0;

        for(int i =0;i<product.length;i++){
            int id = product[i];
            bill += map.get(id)*amount[i];
        }
        if(count%n==0){
            return (bill/100) * (100-discount);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */