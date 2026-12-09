class Solution {
    public void backtrack(List<List<Integer>> list, List<Integer> arr, int[][] graph, int i, int target, boolean vis[]) {
        arr.add(i);
        vis[i] = true;

        if(i == target) {
            list.add(new ArrayList<>(arr));
            vis[i] = false;
            return;
        }

        for(int j = 0; j < graph[i].length; j++) {
            if(!vis[graph[i][j]]) {
                backtrack(list, arr, graph, graph[i][j], target, vis);
                arr.remove(arr.size() - 1);
            }
        }

        vis[i] = false;
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> list = new ArrayList<>();

        backtrack(list, new ArrayList<>(), graph, 0, graph.length - 1, new boolean[graph.length]);

        return list;
    }
}