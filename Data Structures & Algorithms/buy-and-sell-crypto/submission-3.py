class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        maxP = 0
        minSeen = 101

        for price in prices:
            minSeen = min(minSeen, price)
            maxP = max(maxP, price - minSeen)
        return maxP
