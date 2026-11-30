class Cashier {

    HashMap<Integer, Integer> hMap = new HashMap<>();
    int n;
    int discount;
    int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        for(int i=0; i<products.length; i++){
            hMap.put(products[i], prices[i]);
        }

        this.n = n;
        this.discount = discount;
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0;
        for(int i=0; i<product.length; i++){
            bill += hMap.get(product[i]) * amount[i];
        }

        if(count % n == 0){
            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */