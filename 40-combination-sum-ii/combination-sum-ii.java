class Solution {

    List<List<Integer>> ans = new ArrayList<>();
    int[] candidates;
    int target;

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);
        this.candidates = candidates;
        this.target = target;

        dfs(0, 0, new ArrayList<Integer>());

        return ans;
    }

    private void dfs(int i, int sum, List<Integer> curr) {

        if (sum == target) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        if (i >= candidates.length || sum > target) {
            return;
        }

        //add
        curr.add(candidates[i]);
        dfs(i + 1, sum + candidates[i], curr);
        curr.remove(curr.size() - 1);

        //skip
        i++;
        while (i < candidates.length && candidates[i] == candidates[i - 1]) {
            i++;
        }
        dfs(i, sum, curr);
    }
}

/*

    combinations of every thing

    2 cases
        take curr
            increment ptr
        
        skip curr
            increment ptr past all equiv vals

    [1, 1, 4]

    --> 1 x 4 and x 1 4

    --> 1, 1, 4
    
    --> x x 4

*/