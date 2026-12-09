package Graph;


public class degreeClass {

    public void findDegreeInUndirectedGraph(int[][] edges, int nodes) {

        int[] degree = new int[nodes];

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            degree[u]++;
            degree[v]++;
        }

        System.out.println("Undirected Graph Degree:");

        for (int i = 0; i < nodes; i++) {
            System.out.println("Node " + i + " : " + degree[i]);
        }
    }

    public void findDegreeInDirectedGraph(int[][] edges, int nodes) {

        int[] indegree = new int[nodes];
        int[] outdegree = new int[nodes];

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            outdegree[u]++;
            indegree[v]++;
        }

        System.out.println("\nDirected Graph Degree:");

        for (int i = 0; i < nodes; i++) {
            System.out.println("Node " + i +
                    " : Indegree = " + indegree[i] +
                    ", Outdegree = " + outdegree[i]);
        }
    }

    public static void main(String[] args) {

        int nodes = 4;

        int[][] edges = {
                {0, 1},
                {0, 2},
                {1, 2},
                {2, 3}
        };

        degreeClass graph = new degreeClass();

        graph.findDegreeInUndirectedGraph(edges, nodes);

        graph.findDegreeInDirectedGraph(edges, nodes);
    }
}