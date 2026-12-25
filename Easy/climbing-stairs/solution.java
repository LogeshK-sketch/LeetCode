class Solution {
    int[] dp = new int[50];
    public int climbStairs(int n) {
        Arrays.fill(dp,-1);
        return solve(n);
    }

    public int solve(int n){
        if(n <= 2){
            return n;
        }
        if (dp[n] != -1){
            return dp[n];
        }

        dp[n] = solve(n-1)+solve(n-2);

        return dp[n];
    }
}
