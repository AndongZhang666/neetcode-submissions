class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int[] prev = intervals[0];
        List<int[]> lst = new ArrayList<>();
        for (int[] interval : intervals){
            if (prev == interval) continue;
            if (prev[1] < interval[0]){
                lst.add(prev);
                prev = interval;
            } else {
                prev[1] = Math.max(prev[1], interval[1]);
            }
        }
        lst.add(prev);
        return lst.toArray(new int[lst.size()][]);
    }
}
