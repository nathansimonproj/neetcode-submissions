class Solution {

    List<List<Integer>> ans = new ArrayList<>();
    int[] nums;

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        
        Arrays.sort(nums);
        this.nums = nums;

        dfs(0, new ArrayList<Integer>());

        return ans;
    }

    private void dfs(int i, List<Integer> curr) {

        if(i == nums.length) {
            ans.add(new ArrayList<>(curr));
        }

        if(i >= nums.length) {
            return;
        }

        //add
        curr.add(nums[i]);
        dfs(i + 1, curr);
        curr.remove(curr.size() - 1);

        //skip
        i++;
        while(i < nums.length && nums[i] == nums[i - 1]) {
            i++;
        }
        dfs(i, curr);
    }

    /*

        subsets vs combinations

        either skip

        either add

    */
}