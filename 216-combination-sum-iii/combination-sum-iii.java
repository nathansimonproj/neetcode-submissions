class Solution {

    List<List<Integer>> ans = new ArrayList<>();
    int k;
    int n;

    public List<List<Integer>> combinationSum3(int k, int n) {

        this.k = k;
        this.n = n;


        dfs(1, 0, new ArrayList<Integer>());
        return ans;

    }

    private void dfs(int i, int sum, List<Integer> curr) {

        if(sum == n && curr.size() == k) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        if(i > 9 || sum > n || curr.size() > k) {
            return;
        }

        //add case
        curr.add(i);
        dfs(i + 1, sum + i, curr);
        curr.remove(curr.size() - 1);

        //skip
        dfs(i + 1, sum, curr);
    }
}

/*

    cases

        sum == target
            add
            return
        
        sum > target || i out of bounds
            return

    ptr

        take
            add
            recurse
            remove

        skip
            recurse

*/