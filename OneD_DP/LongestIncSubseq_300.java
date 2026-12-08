package OneD_DP;

public class LongestIncSubseq_300 {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        if(n==1) return 1;

        // dp[i] -> length of longest subseq ending at index i
        int[] dp = new int[n];
        int max = 1;

        for(int i=0;i<n;i++) {
            // element itself forms a longest subseq
            dp[i] = 1;
            for(int j=0;j<i;j++) {
                if(nums[i]>nums[j]) {
                    dp[i] = Math.max(dp[i], 1 + dp[j]);
                }
            }

            max = Math.max(max, dp[i]);
        }

        return max;
    }
}
