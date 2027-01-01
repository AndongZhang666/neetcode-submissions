class Solution {
    public int[] getOrder(int[][] tasks) {
        Integer[] idx = new Integer[tasks.length];
        for (int i = 0; i < tasks.length; i++) idx[i] = i;
        Arrays.sort(idx, (x, y) -> Integer.compare(tasks[x][0], tasks[y][0]));

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(a[2], b[2])
        );

        int time = 0, p = 0, count = 0;
        int[] res = new int[tasks.length];

        while (count < tasks.length) {
            // push all tasks that are ready
            while (p < tasks.length && tasks[idx[p]][0] <= time) {
                int j = idx[p++];
                minHeap.offer(new int[]{tasks[j][0], tasks[j][1], j});
            }
            if (minHeap.isEmpty()) {
                // jump time to next task's enqueue time
                time = tasks[idx[p]][0];
                continue;
            }
            int[] t = minHeap.poll();
            res[count++] = t[2];
            time += t[1];
        }
        return res;

    }
}