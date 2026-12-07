class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 0) return 0;
        if(n == 1) return nums[0];
        // int [] total = new int[n];
        // total[0] = nums[0];
        // total[1] = Math.max(nums[0], nums[1]);
        // for(int i = 2; i < n; i++) {
        //     total[i] = Math.max(nums[i] + total[i - 2], total[i - 1]);
        // }
        // return total[n - 1];
        int[] dp = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for(int i = 2; i < n; i++) {
            int r = nums[i] + dp[i - 2];
            int skip = dp[i - 1];

            dp[i] = Math.max(r, skip);
        }
        return dp[n- 1];
    }
}