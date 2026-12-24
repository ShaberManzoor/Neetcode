package Greedy;

public class MaxSubarray_53 {
    public int maxSubArray(int[] nums) {
        if(nums.length==1) return nums[0];

        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;

        for(int num: nums) {
            if(currSum<0) currSum = 0;

            currSum += num;

            maxSum = Math.max(currSum, maxSum);
        }

        return maxSum;
    }
}
