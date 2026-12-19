class Solution {
    Set<Integer> unvisited = new HashSet<>();
    Set<Integer> visited = new HashSet<>();
    Map<Integer, Set<Integer>> map = new HashMap<>();
    int res = 0;

    public int countComponents(int n, int[][] edges) {
        for (int[] edge : edges){
            Set<Integer> set0 = map.getOrDefault(edge[0], new HashSet<Integer>());
            set0.add(edge[1]);
            map.put(edge[0], set0);

            Set<Integer> set1 = map.getOrDefault(edge[1], new HashSet<Integer>());
            set1.add(edge[0]);
            map.put(edge[1], set1);
        }

        for (int i = 0; i < n; i++){
            unvisited.add(i);
        }

        while(!unvisited.isEmpty()){
            dfs(unvisited.iterator().next());
            res += 1;
        }

        return res;

        
    }

    public void dfs(int node){

        if (visited.contains(node)) return;

        visited.add(node);
        unvisited.remove(node);

        if (map.get(node) == null){
            return;
        }

        for (int n : map.get(node)){
            dfs(n);
        }

    }
}
