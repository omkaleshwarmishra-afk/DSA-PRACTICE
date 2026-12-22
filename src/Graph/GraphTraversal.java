package Graph;



import java.util.*;

public class GraphTraversal {

    // DFS Function
    public static void dfs(int node, List<List<Integer>> adj,
                           boolean[] visited, List<Integer> ans) {

        visited[node] = true;
        ans.add(node);

        for (int neighbour : adj.get(node)) {

            if (!visited[neighbour]) {
                dfs(neighbour, adj, visited, ans);
            }
        }
    }

    // DFS Traversal
    public static List<Integer> dfsOfGraph(int V, List<List<Integer>> edges) {

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        for (List<Integer> edge : edges) {

            int u = edge.get(0);
            int v = edge.get(1);

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        List<Integer> ans = new ArrayList<>();
        boolean[] visited = new boolean[V];

        dfs(0, adj, visited, ans);

        return ans;
    }

    // BFS Traversal
    public static List<Integer> bfsOfGraph(int V, List<List<Integer>> edges) {

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        for (List<Integer> edge : edges) {

            int u = edge.get(0);
            int v = edge.get(1);

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        List<Integer> ans = new ArrayList<>();
        boolean[] visited = new boolean[V];

        Queue<Integer> q = new LinkedList<>();

        q.add(0);
        visited[0] = true;

        while (!q.isEmpty()) {

            int node = q.poll();

            ans.add(node);

            for (int neighbour : adj.get(node)) {

                if (!visited[neighbour]) {

                    visited[neighbour] = true;
                    q.add(neighbour);
                }
            }
        }

        return ans;
    }

    // Main Function
    public static void main(String[] args) {

        int V = 5;

        List<List<Integer>> edges = new ArrayList<>();

        edges.add(Arrays.asList(0, 2));
        edges.add(Arrays.asList(0, 3));
        edges.add(Arrays.asList(0, 1));
        edges.add(Arrays.asList(2, 4));

        List<Integer> dfs = dfsOfGraph(V, edges);
        List<Integer> bfs = bfsOfGraph(V, edges);

        System.out.println("DFS Traversal: " + dfs);
        System.out.println("BFS Traversal: " + bfs);
    }

}