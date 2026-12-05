class Solution {

    int max = 0;
    int[][] grid;

    int[][] dirs = { {1, 0}, {-1, 0}, {0, 1}, {0, -1} };

    public int maxAreaOfIsland(int[][] grid) {
        this.grid = grid;

        for(int r = 0; r < grid.length; r++) {
            for(int c = 0; c < grid[0].length; c++) {

                if(grid[r][c] == 1) {
                    max = Math.max(max, dfs(r, c));
                }

            }
        }

        return max;
    }

    private int dfs(int r, int c) {

        if(r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == 0) {
            return 0;
        }
        
        grid[r][c] = 0;
        return 1 + dfs(r + 1, c) + dfs(r - 1, c) + dfs(r, c + 1) + dfs(r, c - 1);
    }

    /*

        loop through each element, if 1 begin dfs and add, set elems to zero

        keep track of max

    */
}