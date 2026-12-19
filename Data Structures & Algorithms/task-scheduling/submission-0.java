class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] arr = new int[26];
        for (char c : tasks){
            arr[c - 65]++;
        }

        PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());
        Deque<Integer> dq = new ArrayDeque<>();
        int total = 0;
        for (int count : arr){
            total += count;
            if (count != 0) q.offer(count);
        }

        int time = 0;
        while(total > 0){
            while(dq.size() < n + 1){
                if (q.size() > 0){
                    dq.offer(q.poll());
                } else{
                    dq.offer(-1);
                }
            }
            int num = dq.poll();
            if (num > 1) q.offer(num - 1);
            if (num > 0) total--;
            time++;
        }
        return time;
    }
}
