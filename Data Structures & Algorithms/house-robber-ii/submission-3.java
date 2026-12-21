class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];

        int[] memo = new int[nums.length];
        Arrays.fill(memo, -1);

        int first = dfs(nums, 0, nums.length-2, memo);

        Arrays.fill(memo, -1);

        int second = dfs(nums, 1, nums.length-1, memo);

        return Math.max(first, second);
    }

    private int dfs(int[] nums, int i, int end, int[] memo){
        if(i > end) return 0;

        if(end == i) return nums[end];

        if(memo[i] != -1) return memo[i];

        return memo[i] = Math.max(dfs(nums, i+1, end, memo), nums[i] + dfs(nums, i+2, end, memo));
    }
}