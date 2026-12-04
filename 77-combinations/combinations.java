class Solution {

    private List<List<Integer>> ans = new ArrayList<>();
    private int n;
    private int k;

    public List<List<Integer>> combine(int n, int k) {
        
        this.n = n;
        this.k = k;

        dfs(1, new ArrayList<>());

        return ans;
    }

    private void dfs(int i, List<Integer> curr) {

        if(i > n + 1) {
            return;
        }

        if(curr.size() == k) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        //add it
        curr.add(i);
        dfs(i + 1, curr);
        curr.remove(curr.size() - 1);

        //skip it
        dfs(i + 1, curr);

    }

    /*

        pick a number
            for the rest of the list
                pick a num
        
        n^k



    */
}