
class Solution {
    public int maxArea(int[] heights) {
        int p1 = 0;
        int p2 = heights.length - 1;
        int max = 0;
        for (int i = 0; i < heights.length; i++){
            int h1 = heights[p1];
            int h2 = heights[p2];
            int area = getArea(heights, p1, p2);
            max = Math.max(area, max);
            if (h1 < h2){
                p1++;
            }
            else {
                p2--;
            }
        }

        return max;
    }

    public static int getArea(int[] heights, int p1, int p2){
        return (p2 - p1) * Math.min(heights[p2], heights[p1]);
    }
}
