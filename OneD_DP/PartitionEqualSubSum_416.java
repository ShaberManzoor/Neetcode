package OneD_DP;

public class PartitionEqualSubSum_416 {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int num: nums) sum += num;

        // cant divide the odd sum array into two equal subsets
        if((sum&1)==1) return false;
        int target = sum>>1;

        // dp[i] -> can we make the subset of sum i from the processed element so far
        boolean dp[] = new boolean[target+1];
        dp[0] = true;

        for(int num: nums) {
            for(int i=target;i>=num;i--) {
                dp[i] = dp[i] || dp[i-num];
            }
        }

        return dp[target];
    }
}
