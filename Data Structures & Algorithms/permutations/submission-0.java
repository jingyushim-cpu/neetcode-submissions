class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> permute(int[] nums) {
        res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        boolean[] used = new boolean[nums.length];
        
        backtrack(nums, curr, used);

        return res;
    }

    private void backtrack(int[] nums, List<Integer> curr, boolean[] used){
        if(curr.size() == nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }

        for(int i = 0; i < nums.length; i++){
            if(used[i]) continue;

            curr.add(nums[i]);
            used[i] = true;

            backtrack(nums, curr, used);

            curr.remove(curr.size() - 1);
            used[i] = false;
        }


    }
}
