class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> rotten = new LinkedList<>();
        int fresh = 0;

        for(int i = 0; i < m; i ++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 2){
                    rotten.offer(new int[]{i, j});
                }
                else if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }

        int count = 0;

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while(!rotten.isEmpty() && fresh > 0){
            int size = rotten.size();

            for(int i = 0; i < size; i++){
                int[] curr = rotten.poll();

                int r = curr[0];
                int c=  curr[1];

                for(int[] dir : dirs){
                    int nr = r + dir[0];
                    int nc = c + dir[1];

                    if(nr < 0 || nc < 0 || nr >= m || nc >= n || grid[nr][nc] != 1){
                        continue;
                    }

                    grid[nr][nc] = 2;
                    fresh--;

                    rotten.offer(new int[]{nr, nc});
                }
            }

            count++;
        }

        
        return fresh == 0 ? count : -1;
    }
}
