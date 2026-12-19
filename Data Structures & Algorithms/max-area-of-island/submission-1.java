class Solution {
    int[][] DIRECTIONS = new int[][]{{0,1}, {0,-1}, {-1,0}, {1,0}};
    public int maxAreaOfIsland(int[][] grid) {
        int res = 0;
        for (int i = 0; i < grid.length; i++){
            for (int j = 0; j < grid[0].length; j++){
                if (grid[i][j] == 1) {
                    int area = dfs(grid, i, j);
                    res = Math.max(res, area);
                }
            }
        }
        return res;
    }

    public int dfs(int[][] grid, int i, int j){
        int area = 1;
        grid[i][j] = 0;
        for (int[] direction : DIRECTIONS) {
            int x = i + direction[0];
            int y = j + direction[1];
            if (x < 0 || x >= grid.length || y < 0 || y >= grid[0].length) continue;
            if (grid[x][y] == 1){
                area += dfs(grid, x, y);
            }
        }
        return area;
    }
}
