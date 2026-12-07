class Solution {

    // Set<List<Integer>> res;
    List<List<Integer>> res;

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        res = new ArrayList<>();
        Arrays.sort(candidates);

        List<Integer> curr = new ArrayList<>();

        backtrack(candidates, 0, target, curr);

        return res;
    }

    private void backtrack(int[] candidates, int start, int remaining, List<Integer> curr){
        if(remaining == 0){
            res.add(new ArrayList<>(curr));
            return;
        }
        if(remaining < 0 || start >= candidates.length) return;

        curr.add(candidates[start]);
        backtrack(candidates, start+1, remaining - candidates[start], curr);
        curr.remove(curr.size() - 1);

        while(start + 1 < candidates.length && candidates[start] == candidates[start + 1]){
            start++;
        }
        backtrack(candidates, start + 1, remaining, curr);
    }
}
