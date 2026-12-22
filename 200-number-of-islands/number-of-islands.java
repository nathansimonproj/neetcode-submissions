class Solution {

    private int[][] dirs = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

    public int numIslands(char[][] grid) {

        int islands = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {

                if (grid[r][c] == '1') {
                    islands++;
                    dfs(grid, r, c);
                }
            }
        }

        return islands;
    }

    private void dfs(char[][] grid, int r, int c) {

        grid[r][c] = '0';
        
        for(int[] dir : dirs) {

            int nr = r + dir[0], nc = c + dir[1];

            if(nr < 0 || nr >= grid.length || nc < 0 || nc >= grid[0].length || grid[nr][nc] != '1') {
                continue;
            }

            dfs(grid, nr, nc);
        }
    }
}

/*

    dfs, when you see an island, increment, dfs on its neighbors to set the rest to non island to avoid infinite recursion

*/