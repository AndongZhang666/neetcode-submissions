class Solution {

    boolean[][] map;
    int[][] directions = {{0,1}, {1,0}, {-1,0}, {0,-1}};
    boolean p;
    boolean a;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < heights.length; i++){
            for (int j = 0; j < heights[0].length; j++){
                map = new boolean[heights.length][heights[0].length];
                p = false;
                a = false;
                dfs(heights, i, j);
                if (a && p){
                    res.add(new ArrayList<Integer>(List.of(i, j)));
                }
            }
        }
        return res;
    }

    public void dfs(int[][] heights, int i, int j){
        map[i][j] = true;
        if (i == 0 || j == 0){
            p = true;
        }
        if (i == heights.length - 1 || j == heights[0].length - 1){
            a = true;
        }

        for (int[] d : directions){
            int x = i + d[0];
            int y = j + d[1];
            if (x < 0 || x >= heights.length || y < 0 || y >= heights[0].length){
                continue;
            }
            if (!(p && a) && !map[x][y] && heights[i][j] >= heights[x][y]){
                dfs(heights, x, y);
            }
        }
        return;
    }
}
