class Solution {
    public int maxDistance(int[][] grid) {
        
        int l = 0;
        int w = 0;
        Queue<int[]> q = new LinkedList<>();

        int[][] dirs = { {1, 0}, {-1, 0}, {0, 1}, {0, -1} };

        for(int r = 0; r < grid.length; r++) {
            for(int c = 0; c < grid[0].length; c++) {
                if(grid[r][c] == 1) {
                    q.offer(new int[] {r, c});
                    l++;
                }
                else {
                    w++;
                }
            }
        }

        if(l == 0 || w == 0) {
            return -1;
        }

        int max = 0;
        while(!q.isEmpty()) {

            int size = q.size();
            max++;
            for(int i = 0; i < size; i++) {

                int[] curr = q.poll();
                int r = curr[0], c = curr[1];

                for(int[] dir : dirs) {

                    int nr = r + dir[0], nc = c + dir[1];

                    if(nr < 0 || nr >= grid.length || nc < 0 || nc >= grid[0].length || grid[nr][nc] != 0) {
                        continue;
                    }

                    q.offer(new int[] {nr, nc} );
                    grid[nr][nc] = -1;
                }
            }
        }

        return max - 1;
    }
}

/*

    n x n grid

    0 , 1

    0 == water

    1 == land

    water cell
        distance to the nearest land cell is maximized and return the distance
    

    manhattan distance
        distance between (x0, y0) and (x1, y1) is abs(x0 - x1) + abs(y0 - y1)

    multi source bfs from each land node   
        when we reach a water node, check against the max, set to -1, loop until queue empty

*/