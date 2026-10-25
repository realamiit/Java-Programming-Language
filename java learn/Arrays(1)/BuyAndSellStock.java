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

/*
we can cheak it to add some more element tha t the outout is
 change becausewe add unique elemement in the code and the same array 
 butt  when we put the same example in the also existing in the element in the array the output is note change actualy     
*/