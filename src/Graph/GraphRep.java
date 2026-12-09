package Graph;


import java.util.ArrayList;
import java.util.List;

public class GraphRep {

    int adjMatrix[][];

    List<List<Integer>> adjList;

    GraphRep(int nodes){
        adjMatrix = new int[nodes][nodes];
        adjList = new ArrayList<>();
        for(int i =0; i<nodes;i++){
            adjList.add(new ArrayList<>());
        }
    }
    // ->[[0,2],[0,1],[2,0]]
    public void addEdgesInMatrix(int edges[][] , boolean isDirected) {
        for (int edge[] : edges) {
            int u = edge[0];
            int v = edge[1];
            // directed
            if (isDirected) {
                adjMatrix[u][v] = 1;
            } else {
                // undirected
                adjMatrix[u][v] = 1;
                adjMatrix[v][u] = 1;
            }

        }
    }
    public void addEdgesWithWeightInMatrix(int edges[][] , boolean isDirected) {
        for (int edge[] : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[3];
            // directed
            if (isDirected) {
                adjMatrix[u][v] = w;
            } else {
                // undirected
                adjMatrix[u][v] = w;
                adjMatrix[v][u] = 1;
            }

        }
    }
    public void addEdgesInList(int edges[][] , boolean isDirected) {
        for (int edge[] : edges) {
            int u = edge[0];
            int v = edge[1];
            // directed
            if (isDirected) {
                adjList.get(u).add(v);
            } else {
                // undirected
                adjList.get(u).add(v);
                adjList.get(v).add(u);
            }

        }
    }
    public  void printMatrix(){
        for(int i =0; i<adjMatrix.length; i++){
            System.out.print("row " + "--> ");
            for(int j  = 0; j<adjMatrix[i].length;j++){
                System.out.print(adjMatrix[i][j] + ",");
            }
            System.out.println();
        }

    }
     public void printList(){
        for(int i =0; i<adjList.size();i++){
            System.out.print(i + "->");
            System.out.print("[");
            for(int j=0;j<adjList.get(i).size();j++){
                System.out.print(adjList.get(i).get(j));
                if(j!= adjList.get(i).size()-1){
                    System.out.print(", ");
                }
            }
            System.out.print("]");
            System.out.println();
        }
     }


        public static void main(String[] args) {

        int edges[][] = {{0,2},{0,1},{1,3}};
        int nodes = 4;
//            System.out.println("Directed Graph");
//        GraphRep graph = new GraphRep(nodes);
//        graph.addEdgesInMatrix(edges,false);
//        graph.printMatrix();
//            System.out.println("Undirected Graph");
//            GraphRep graph1 = new GraphRep(nodes);
//            graph1.addEdgesInMatrix(edges,true);
//            graph1.printMatrix();

//            int edges[][] = {{0,2 ,10},{0,1,20},{1,3,30}};
//            int nodes = 4;
//            System.out.println("Weighted Directed Graph");
//        GraphRep graph = new GraphRep(nodes);
//        graph.addEdgesWithWeightInMatrix(edges,false);
//        graph.printMatrix();
//            System.out.println("weighted Undirected Graph");
//            GraphRep graph1 = new GraphRep(nodes);
//            graph1.addEdgesWithWeightInMatrix(edges,true);
//            graph1.printMatrix();


            System.out.println("UnDirected Graph");
        GraphRep graph = new GraphRep(nodes);
        graph.addEdgesInList(edges,false);
        graph.printList();
            System.out.println("directed Graph");
            GraphRep graph1 = new GraphRep(nodes);
            graph1.addEdgesInList(edges,true);
            graph1.printList();

        }

        }

