class Solution {
    int[][] visited;
    int[][] DIRECTIONS;

    public int islandPerimeter(int[][] grid) {
        DIRECTIONS = new int[][]{{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
        visited = new int[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++){
            for (int j = 0; j < grid[0].length; j++){
                if (grid[i][j] == 1) return dfs(grid, i, j);
            }
        }
        return 0;
    }

    public int dfs(int[][] grid, int x, int y){
        if (x < 0 || x >= grid.length || y < 0 || y >= grid[0].length) return 1;
        if (visited[x][y] == 1) return 0;
        if (grid[x][y] == 0) return 1;

        visited[x][y] = 1;
        int res = 0;
        for (int[] d : DIRECTIONS){
            res += dfs(grid, x + d[0], y + d[1]);
        }
        return res;
    }
}