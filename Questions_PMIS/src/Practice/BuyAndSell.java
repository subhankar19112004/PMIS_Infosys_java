package Practice;

public class BuyAndSell {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        int maxProfit = 0;
        int min = prices[0];

        for(int i = 1; i < prices.length; i++) {
            if(prices[i] - min > maxProfit) {
                maxProfit = prices[i] - min;
            }
            if(prices[i] < min) {
                min = prices[i];
            }
        }
        System.out.println(maxProfit);
    }
}
