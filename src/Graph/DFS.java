package Graph;

import java.util.*;

 class Main1 {

    public static ArrayList<Integer> DFS(ArrayList<ArrayList<Integer>> adj) {

        ArrayList<Integer> res = new ArrayList<>();

        int v = adj.size();
        boolean visited[] = new boolean[v];

        for (int i = 0; i < v; i++) {
            if (!visited[i]) {
                dfsUtil(i, visited, adj, res);
            }
        }

        return res;
    }

    public static void dfsUtil(int node, boolean visited[],
                               ArrayList<ArrayList<Integer>> adj,
                               ArrayList<Integer> res) {

        visited[node] = true;
        res.add(node);

        for (int neighbour : adj.get(node)) {
            if (!visited[neighbour]) {
                dfsUtil(neighbour, visited, adj, res);
            }
        }
    }

    public static void main(String[] args) {

        int V = 5;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Undirected graph
        adj.get(0).add(1);
        adj.get(0).add(2);

        adj.get(1).add(0);
        adj.get(1).add(3);
        adj.get(1).add(4);

        adj.get(2).add(0);

        adj.get(3).add(1);

        adj.get(4).add(1);

        ArrayList<Integer> result = DFS(adj);

        System.out.println("DFS Traversal: " + result);
    }
}
