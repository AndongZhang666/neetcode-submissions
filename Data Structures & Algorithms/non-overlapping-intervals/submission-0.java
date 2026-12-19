class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int[] pre = intervals[0];
        int res = 0;
        for (int i = 1; i < intervals.length; i++){
            int[] cur = intervals[i];
            if (cur[0] >= pre[1]) {
                pre = cur;
            }
            else if (cur[1] <= pre[1]) {
                res++;
                pre = cur;
            } else {
                res++;
            }
        }

        return res;
    }
}
