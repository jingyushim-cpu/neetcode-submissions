class Solution {
    public int jump(int[] nums) {
        int count = 0, curr = 0, max = 0;

        for(int i = 0; i < nums.length -1; i++){
            max = Math.max(max, nums[i] + i);

            if(curr == i){
                count++;
                curr = max;
            }
        }

        return count;
    }
}
