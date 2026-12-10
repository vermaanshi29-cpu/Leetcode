
class Solution {
    public int longestIdealString(String s, int k) {
        int[] dp = new int[26];
        int ans = 0;

        for (char ch : s.toCharArray()) {
            int c = ch - 'a';
            int best = 0;

            for (int j = Math.max(0, c - k); j <= Math.min(25, c + k); j++) {
                best = Math.max(best, dp[j]);
            }

            dp[c] = Math.max(dp[c], best + 1);
            ans = Math.max(ans, dp[c]);
        }

        return ans;
    }
}
