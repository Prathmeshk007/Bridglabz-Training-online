class max_profit {
    public static void main(String[] args) {
        int[] prices = {70, 15, 50, 30, 65, 40};

        int min = prices[0];
        int buy = 0, sell = 0, profit = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] - min > profit) {
                profit = prices[i] - min;
                buy = min;
                sell = prices[i];
            }

            if (prices[i] < min) {
                min = prices[i];
            }
        }

        System.out.println("Best Trade Profit: Rs " + profit);
        System.out.println("Buy @ Rs " + buy + ", Sell @ Rs " + sell);
    }
}