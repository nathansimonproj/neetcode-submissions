class Solution {

    List<List<Integer>> ans = new ArrayList<>();
    boolean[] seen;
    int[] nums;


    public List<List<Integer>> permute(int[] nums) {
        
        this.nums = nums;
        seen = new boolean[nums.length];
        dfs(new ArrayList<Integer>());

        return ans;


    }

    private void dfs(List<Integer> curr) {

        if(curr.size() == nums.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i = 0; i < nums.length; i++) {

            if(seen[i]) {
                continue;
            }

            seen[i] = true;
            curr.add(nums[i]);
            dfs(curr);
            seen[i] = false;
            curr.remove(curr.size() - 1);

        }

    }
}

/*

    pick a number

    pick a number --> remove it from the set

    pick a number to start from
        create all permutations from there

    loop through
        either choose to add that num

    brute force
        give each branch its available choices

        add and remove as it changes    

*/