public class BuyAndSellStock {
    public static int Treading(int prices[]) {
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int i=0; i < prices.length; i++) {
            if(buyPrice  < prices[i] ) {
                int profit = prices[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit);
            } else {
                buyPrice = prices[i];
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        int prices[] = {3, 5, 6, 8, 2, 4, 9, 5 , 14, 15};  
        System.out.println(Treading(prices));
    }
}

// the Output is 12