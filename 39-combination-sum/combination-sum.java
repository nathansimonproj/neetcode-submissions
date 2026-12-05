class Solution {

    private int[] candidates;
    private int target;
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        
        this.candidates = candidates;
        this.target = target;

        dfs(0, 0, new ArrayList<Integer>());


        return ans;

    }

    private void dfs(int i, int sum, List<Integer> curr) {

        if(sum == target) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        if(i >= candidates.length || sum > target) {
            return;
        }

        //cases
        //add curr num --> stay on curr num
        curr.add(candidates[i]);
        dfs(i, sum + candidates[i], curr);
        curr.remove(curr.size() - 1);

        //skip curr num
        dfs(i + 1, sum, curr);
    }
}

/*

    candidates is strictly positive

    all unique

    pick this num as many times as you want

    skip it

*/