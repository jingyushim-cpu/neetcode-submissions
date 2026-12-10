class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        res = new ArrayList<>();   

        backtrack(0, new ArrayList<Integer>(), nums);

        return res;
    }

    private void backtrack(int index, List<Integer> curr, int[] nums){
        res.add(new ArrayList<>(curr));

        for(int i = index; i < nums.length; i++){
            if(i > index && nums[i] == nums[i-1]) continue;

            curr.add(nums[i]);
            backtrack(i+1, curr, nums);
            curr.remove(curr.size()-1);
        }
    }
}
