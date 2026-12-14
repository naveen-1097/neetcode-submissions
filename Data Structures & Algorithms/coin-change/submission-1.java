class Solution {
    public int coinChange(int[] coins, int amount) {
                int[][] dp = new int[coins.length][amount+1];
                for(int[] dps: dp){
                    Arrays.fill(dps,-1);
                }
        int a = coin(coins,amount,0,dp);
        return a == Integer.MAX_VALUE ? -1: a;
    }
    int coin(int[] coins, int amount,int index,int[][] dp){
        
        if(amount == 0){
            return 0;
        }
        if(amount<0){
                return Integer.MAX_VALUE;
        }
        if(dp[index][amount]!=-1){
            return dp[index][amount];
        }
        int max = Integer.MAX_VALUE;
        for(int i = index;i<coins.length;i++){
            if(coins[i]<=amount){
                int result = coin(coins, amount - coins[i], i,dp);

                if(result != Integer.MAX_VALUE){
                 max = dp[index][amount]=Math.min(max, 1 + result);
                }
            }
        }
        return max;

    }
}
