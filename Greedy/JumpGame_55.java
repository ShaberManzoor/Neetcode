package Greedy;

public class JumpGame_55 {
    public boolean canJump(int[] nums) {
        // farthest index we can reach 
        int farthest = 0;

        for(int i=0;i<nums.length;i++) {
            if(farthest<i) return false;

            if(i+nums[i]>farthest) farthest = i+nums[i];

            if(farthest>=nums.length-1) return true;
        }

        return true;
    }
}
