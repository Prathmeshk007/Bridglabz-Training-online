class max_profit {
    public static void main(String[] args) {

        int[] prices = {70, 15, 50, 30, 65, 40};
        int profit = 0;

        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {

                if (prices[j] - prices[i] > profit) {
                    profit = prices[j] - prices[i];
                }
            }
        }

        System.out.println("Maximum Profit: Rs " + profit);
    }
}