class Solution {
    List<Integer>[] graph;
    boolean [] visited;
    public void dfs(int node){
        if(visited[node]) return;
        visited[node] = true;
        for(int i:graph[node]){
            dfs(i);
        }
    }
    public int countComponents(int n, int[][] edges) {
        graph = new ArrayList[n];
        visited = new boolean[n];
        int result=0;
        for(int i=0;i<n;i++){
            graph[i] = new ArrayList<>();
        }
        for(int i=0;i<edges.length;i++){
            graph[edges[i][0]].add(edges[i][1]);
            graph[edges[i][1]].add(edges[i][0]);
        }
        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(i);
                result++;
            }
        }
        return result;
    }
}
