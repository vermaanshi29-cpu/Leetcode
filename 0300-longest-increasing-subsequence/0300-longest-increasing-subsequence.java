class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][n + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= n; j++) {
                dp[i][j] = -1;
            }
        }

        return length(0, -1, nums, dp);
    }

    public int length(int idx, int prev, int[] nums, int[][] dp) {

        if (idx == nums.length) {
            return 0;
        }

        if (dp[idx][prev + 1] != -1) {
            return dp[idx][prev + 1];
        }

        int take = 0;
        if (prev == -1 || nums[idx] > nums[prev]) {
            take = 1 + length(idx + 1, idx, nums, dp);
        }

        int skip = length(idx + 1, prev, nums, dp);

        int ans = Math.max(take, skip);

        dp[idx][prev + 1] = ans;

        return ans;
    }
}

