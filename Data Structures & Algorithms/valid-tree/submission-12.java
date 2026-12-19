class Solution {

    HashSet<Integer> visiting = new HashSet<>();
    HashSet<Integer> visited = new HashSet<>();
    HashMap<Integer, List<Integer>> map;
    boolean complete = false;

    public boolean validTree(int n, int[][] edges) {
        if (n == 1 && edges.length == 0) return true;

        map = new HashMap<>();
        for (int[] edge : edges){
            List<Integer> list0 = map.getOrDefault(edge[0], new ArrayList<Integer>());
            list0.add(edge[1]);
            map.put(edge[0], list0);
            List<Integer> list1 = map.getOrDefault(edge[1], new ArrayList<Integer>());
            list1.add(edge[0]);
            map.put(edge[1], list1);
        }

        if (map.size() != n) return false;
        return dfs(-1, -1, 0) && visited.size() == n;

    }

    public boolean dfs(int prev1, int prev2, int curr){
        if (prev2 != curr && visiting.contains(curr)) return false;
        visiting.add(curr);
        System.out.println(visiting.size());
        if (!visited.contains(curr)) visited.add(curr);

        if (map.get(curr) == null) return false;
        for (Integer n : map.get(curr)){
            if (n != prev1 && !dfs(curr, prev1, n)) return false;
        }

        visiting.remove(curr);

        return true;
    }
}
