class Solution {

    public void islandsAndTreasure(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 0) queue.offer(new int[]{i, j});
            }
        }

        while(!queue.isEmpty()){
            int[] curr = queue.poll();

            int r = curr[0];
            int c = curr[1];

            for(int[] dir : dirs){
                int nr = r + dir[0];
                int nc = c + dir[1];

                if(nr < 0 || nc < 0 || nr >= m || nc >= n) continue;

                if(grid[nr][nc] != Integer.MAX_VALUE){
                    continue;
                }

                grid[nr][nc] = grid[r][c] + 1;

                queue.offer(new int[]{nr, nc});
            }
        }
    }
}
