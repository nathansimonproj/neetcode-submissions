class Solution {

    int[][] dirs = { {1, 0}, {-1, 0}, {0, 1}, {0, -1} };

    public int numIslands(char[][] grid) {
        
        int num = 0;

        for(int r = 0; r < grid.length; r++) {
            for(int c = 0; c < grid[0].length; c++) {

                if(grid[r][c] == '1') {
                    num++;
                    dfs(r, c, grid);
                }

            }
        }

        return num;
    }

    private void dfs(int r, int c, char[][] grid) {

        if(grid[r][c] == '0') {
            return;
        }

        grid[r][c] = '0';
        for(int[] dir : dirs) {

            int nr = r + dir[0], nc = c + dir[1];

            if(nr < 0 || nr >= grid.length || nc < 0 || nc >= grid[0].length) {
                continue;
            }

            dfs(r + dir[0], c + dir[1], grid);

        }

    }

}