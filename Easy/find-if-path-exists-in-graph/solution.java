class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(v).add(u);
            adj.get(u).add(v);
        }

        return BFS(source, destination, n, adj);
    }

    boolean BFS (int start, int end, int n, ArrayList<ArrayList<Integer>> adj){
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();

        q.add(start);
        visited[start] = true;

        while (!q.isEmpty()){
            int node = q.poll();
            if (node == end){
                return true;
            }

            for (int i : adj.get(node)){
                if (!visited[i]){
                    visited[i] = true;
                    q.add(i);
                    if (i == end){
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
