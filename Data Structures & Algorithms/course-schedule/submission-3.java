class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        for (int[] p : prerequisites) graph.get(p[0]).add(p[1]); // p[0] depends on p[1]

        // 0 = unvisited, 1 = on current path, 2 = verified safe
        int[] state = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0 && hasCycle(graph, state, i)) return false;
        }
        return true;
    }

    private boolean hasCycle(List<List<Integer>> graph, int[] state, int node) {
        if (state[node] == 1) return true;   // back edge → cycle
        if (state[node] == 2) return false;  // already proven acyclic

        state[node] = 1;
        for (int next : graph.get(node)) {
            if (hasCycle(graph, state, next)) return true;
        }
        state[node] = 2;                     // fully explored, no cycle
        return false;
    }
}