class Solution {
    public int maxProfit(int[] prices) {
           int[][] dp = new int[prices.length][2];

for (int[] row : dp) {
    Arrays.fill(row, -1);
}
        return check(prices,0,1,dp);

    }


         static int check(int[] prices, int i, int buy,int[][] dp){

        if(i >= prices.length){
            return 0;
        }
        
        if(dp[i][buy]!=-1){
            return dp[i][buy];
        }
int prof = Integer.MIN_VALUE;
        if(buy==1){
       int p1 = -prices[i]+  check(prices,i+1,0,dp); 
                   int skip = check(prices, i + 1, 1,dp);
       prof = Math.max(skip,p1);

        }
        else{
            int p2 = prices[i]+  check(prices,i+2,1,dp); 
                        int skip = check(prices, i + 1, 0,dp);
                   prof = Math.max(skip,p2);

        }
        return dp[i][buy] = prof;

    }
}
