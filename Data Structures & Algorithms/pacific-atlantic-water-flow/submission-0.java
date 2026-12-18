
class Solution {

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int n = heights.length;
        int m = heights[0].length;

        boolean[][] pacific = new boolean[n][m];
        boolean[][] atlantic = new boolean[n][m];

        // Pacific: left and top borders
        for (int i = 0; i < n; i++) {
            dfs(i, 0, pacific, heights);
        }

        for (int i = 0; i < m; i++) {
            dfs(0, i, pacific, heights);
        }

        // Atlantic: right and bottom borders
        for (int i = 0; i < n; i++) {
            dfs(i, m - 1, atlantic, heights);
        }

        for (int i = 0; i < m; i++) {
            dfs(n - 1, i, atlantic, heights);
        }

        // Find cells that can reach both oceans
        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    res.add(Arrays.asList(i, j));
                }
            }
        }

        return res;
    }

    private void dfs(int i, int j, boolean[][] visited, int[][] heights) {

        if (i < 0 || i >= heights.length || j < 0 || j >= heights[0].length || visited[i][j]) {
            return;
        }

        visited[i][j] = true;

        if (i > 0 && heights[i - 1][j] >= heights[i][j]) {
            dfs(i - 1, j, visited, heights);
        }

        if (i + 1 < heights.length && heights[i + 1][j] >= heights[i][j]) {
            dfs(i + 1, j, visited, heights);
        }

        if (j > 0 && heights[i][j - 1] >= heights[i][j]) {
            dfs(i, j - 1, visited, heights);
        }

        if (j + 1 < heights[0].length && heights[i][j + 1] >= heights[i][j]) {
            dfs(i, j + 1, visited, heights);
        }
    }
}
