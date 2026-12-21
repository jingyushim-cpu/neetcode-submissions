class Solution {
    int[] memo;

    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];

        memo = new int[nums.length];
        Arrays.fill(memo, -1);
        int first = dfs(Arrays.copyOf(nums, nums.length-1), 0);

        Arrays.fill(memo, -1);
        int second = dfs(nums, 1);

        return Math.max(first, second);
    }

    private int dfs(int[] nums, int i ){
        if(i >= nums.length) return 0;

        if(memo[i] != -1) return memo[i];

        return memo[i] = Math.max(dfs(nums, i+1), nums[i] + dfs(nums, i+2));
    }
}