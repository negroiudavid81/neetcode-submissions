class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        min = prices[0]
        sold = 0
        for i in prices:
            sold = max (sold, i-min)
            if i<min:
                min = i
        return sold