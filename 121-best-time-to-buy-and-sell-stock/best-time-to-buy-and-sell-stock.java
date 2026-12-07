class Solution {
    public int maxProfit(int[] prices) {
		int maxP = 0;
		int buy = prices[0];
		for(int i = 0; i < prices.length; i++) {
			int profit = prices[i] - buy; 
			if(prices[i] < buy) {
				buy = prices[i];
				profit = 0;
			}
			maxP = Math.max(maxP, profit);
		}
		
		return maxP;
	}
}