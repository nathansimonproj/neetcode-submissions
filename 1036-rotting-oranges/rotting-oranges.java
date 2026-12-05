class Solution {

    
    public int orangesRotting(int[][] grid) {
        

        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        int time = 0;

        int[][] dirs = { {1, 0}, {-1, 0}, {0, 1}, {0, -1} };

        for(int r = 0; r < grid.length; r++) {
            for(int c = 0; c < grid[0].length; c++) {
                
                if(grid[r][c] == 2) {
                    q.offer(new int[] {r, c});
                }

                else if (grid[r][c] == 1) {
                    fresh++;
                }
            }
        }

        while(!q.isEmpty() && fresh > 0) {
            
            //pop whole level
            int size = q.size();
            for(int i = 0; i < size; i++) {

                //process each orange in the level
                int[] orange = q.poll();
                int r = orange[0], c = orange[1];
                for(int[] dir : dirs) {
                    int nr = r + dir[0], nc = c + dir[1];

                    //if neighbor out of bounds or not a fresh orange --> continue, if a fresh orange --> turn it rotten and add to the queue
                    if(nr < 0 || nr >= grid.length || nc < 0 || nc >= grid[0].length || grid[nr][nc] != 1) {
                        continue;
                    }

                    grid[nr][nc] = 2;
                    fresh--;
                    q.offer(new int[] {nr, nc} );
                }
            }
            time++;
        }

        return fresh == 0 ? time : -1;
    }

    
}

/*

    multi source bfs


    bfs

    queue
    while q not empty
        pop
        add children
        process
    

    add all rotten oranges

    count all fresh oranges

    bfs
*/