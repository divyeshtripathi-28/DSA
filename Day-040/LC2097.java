class Solution {
Map<Integer, List> graph = new HashMap<>();
List<int[]> result = new ArrayList<>();

public int[][] validArrangement(int[][] pairs) {
    Map<Integer, Integer> degree = new HashMap<>();
    for (int[] pair : pairs) {
        int u = pair[0];
        int v = pair[1];
        graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
        degree.put(u, degree.getOrDefault(u, 0) + 1);
        degree.put(v, degree.getOrDefault(v, 0) - 1);
    }
    int start = pairs[0][0];
    for (int node : degree.keySet()) {
        if (degree.get(node) == 1) {
            start = node;
            break;
        }
    }

    dfs(start);
    
    Collections.reverse(result);
    return result.toArray(new int[result.size()][]);
}
private void dfs(int node) {
    List<Integer> neighbors = graph.get(node);
    while (neighbors != null && !neighbors.isEmpty()) {
        int next = neighbors.remove(neighbors.size() - 1);
        dfs(next);
        
        result.add(new int[]{node, next});
    }
}

}