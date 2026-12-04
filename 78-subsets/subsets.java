class Solution {

    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        
        dfs(nums, 0, new ArrayList<Integer>());

        return ans;
    }

    private void dfs(int[] nums, int i, List<Integer> curr) {

        if(i == nums.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        //add
        curr.add(nums[i]);
        dfs(nums, i + 1, curr);
        curr.remove(curr.size() - 1);

        dfs(nums, i + 1, curr);

    }
}

/*

    subsets

    int[] nums

    at each stage either add or skip

    recurse from there

*/