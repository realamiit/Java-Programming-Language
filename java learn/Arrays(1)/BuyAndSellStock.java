public class BuyAndSellStock {
    public static int stocks(int prices[]) {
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
        int prices[] = {3, 5, 6, 8, 2, 4, 9, 14};  
        System.out.println(stocks(prices));
    }
}

// the Output is 7