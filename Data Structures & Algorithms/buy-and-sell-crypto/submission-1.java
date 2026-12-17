class Solution {
    public int maxProfit(int[] prices) {
        int low = prices[0];
        int res = 0;
        for (int i = 1; i < prices.length; i++){
            if(prices[i] < low){
                low = prices[i];
            }
            else{
                int dif = prices[i] - low;
                res = Math.max(res, dif);
            }
        }
        return res;
    }
}
