class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int stone : stones) {
            maxHeap.offer(stone);
        }
        while (maxHeap.size() > 1){
            int s1 = maxHeap.poll();
            int s2 = maxHeap.poll();
            if (s2 != s1) maxHeap.offer(s1 - s2);
        }
        if (maxHeap.size() == 0) return 0;
        else return maxHeap.poll();
    }
}
