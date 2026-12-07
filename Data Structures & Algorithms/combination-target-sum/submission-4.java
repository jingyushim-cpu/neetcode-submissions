class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        backtrack(nums, 0, target, curr);

        return res;
    }

    private void backtrack(int[] nums, int start, int remaining, List<Integer> curr){

        if(remaining == 0){
            res.add(new ArrayList<>(curr));
            return;
        }
        if(remaining < 0 || start >= nums.length) return;

        curr.add(nums[start]);
        backtrack(nums, start, remaining - nums[start], curr);
        curr.remove(curr.size() - 1);
        backtrack(nums, start + 1, remaining, curr);
        
    }
}
