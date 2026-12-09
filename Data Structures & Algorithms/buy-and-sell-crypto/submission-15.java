class Solution {
    public int maxProfit(int[] prices) {
        if (prices.length == 1){
            return 0;
        }
        int right = prices.length - 1;
        int bestSellPrice = 0;
        int profit = 0;
        int bestProfit = 0;

        while (right >= 0){
            int sellPrice = prices[right];

            bestSellPrice = Math.max(bestSellPrice, sellPrice);

            profit = bestSellPrice - sellPrice;

            bestProfit = Math.max(profit, bestProfit);

            right--;
        }

        return bestProfit;
    }
}
