class Solution {

    public int maxDistance(int[][] grid) {
        

        int[][] dirs = { {1, 0}, {-1, 0}, {0, 1}, {0, -1} };
        
        Queue<int[]> q = new LinkedList<>();
        int water = 0;
        for(int r = 0; r < grid.length; r++) {
            for(int c = 0; c < grid[0].length; c++) {

                if(grid[r][c] == 1) {
                    q.offer(new int[] {r, c});
                }

                else {
                    water++;
                }
            }
        }

        if(q.isEmpty() || water == 0) {
            return -1;
        }

        //process each node, keep track of distance, once queue is empty, return distance
        int ans = 0;
        while(!q.isEmpty()) {

            int size = q.size();
            ans++;
            for(int i = 0; i < size; i++) {
                int[] curr = q.poll();

                int r = curr[0], c = curr[1];

                for(int[] dir : dirs) {
                    int nr = r + dir[0], nc = c + dir[1];

                    if(nr < 0 || nr >= grid.length || nc < 0 || nc >= grid[0].length || grid[nr][nc] != 0) {
                        continue;
                    }

                    grid[nr][nc] = 1;
                    q.offer(new int[] {nr, nc} );
                }
            }
        }

        return ans - 1;

    }
}

/*

    n x n grid --> furthest away --> last node

    initialize queue w all land cells

    multi sourced bfs

    return last node in queue

*/