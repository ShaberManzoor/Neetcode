package Greedy;

public class JumpGameII_45 {
    public int jump(int[] nums) {
        int jumps = 0;
        int currEnd = 0; // farthest we can reach with the current jumps
        int farthest = 0; // farthest we can reach with in current range

        for(int i=0;i<nums.length-1;i++) {
            farthest = Math.max(farthest, i + nums[i]);

            if(i==currEnd) {
                jumps++;
                currEnd = farthest;

                if(currEnd>=nums.length-1) break;
            }
        }

        return jumps;
    }
}
