class Cashier {
   HashMap<Integer,Integer> map;
   int n;
   int discount;
   int cnt=0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        map=new HashMap<>();
        this.n=n;
        cnt=0;
        this.discount=discount;
         for(int i=0;i<products.length;i++){
            map.put(products[i],prices[i]);
         }

    }
    
    public double getBill(int[] product, int[] amount) {
        cnt++;
        double ans=0;
        for(int i=0;i<product.length;i++){
            ans+=(map.get(product[i])*amount[i]);
        }
        if(cnt%n==0){
            double dis=(discount*ans)/(double)(100);
            ans-=dis;
        }
        return ans;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */