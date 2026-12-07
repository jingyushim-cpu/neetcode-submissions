class Solution {
    public boolean canJump(int[] nums) {
        int curr = 0;
        int max = 0;

        for(int i = 0; i < nums.length; i ++){
            curr = Math.max(curr-1, nums[i]);

            if(curr == 0) break;

            max = i + curr;

            if(max >= nums.length-1) return true;
        }



        return max >= nums.length-1;
    }
}
