class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length , min = Integer.MAX_VALUE , max = Integer.MIN_VALUE;

        for(int i=0;i<prices.length;i++)
        {
            if(min>prices[i])
            min=prices[i];

            max=Math.max(max,prices[i]-min);
        }

        return max;
    }
}
