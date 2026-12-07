class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        backtrack(nums, 0, target, curr, res);

        return res;
    }

    private void backtrack(int[] nums, int start, int remaining, List<Integer> curr, List<List<Integer>> res){

        if(remaining == 0){
            res.add(new ArrayList<>(curr));
            return;
        }
        if(remaining < 0) return;

        for(int i = start; i < nums.length; i++){
            curr.add(nums[i]);

            backtrack(nums, i, remaining - nums[i], curr, res);

            curr.remove(curr.size() - 1);
        }
    }
}
