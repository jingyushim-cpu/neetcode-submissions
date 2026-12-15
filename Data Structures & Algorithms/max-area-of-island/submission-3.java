class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int max = 0;

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1){
                    max = Math.max(max, backtrack(1, i, j, grid));
                }
            }
        }

        return max;
    }

    private int backtrack(int count, int i, int j, int[][] grid){
        if(i < 0 || j < 0 || i > grid.length-1 || j > grid[0].length-1 || grid[i][j] == 0){
            return 0;
        }

        grid[i][j] = 0;

        count += backtrack(1, i+1, j, grid);
        count += backtrack(1, i-1, j, grid);
        count += backtrack(1, i, j+1, grid);
        count += backtrack(1, i, j-1, grid);

        return count;
    }
}
