package Graph;

import java.util.ArrayList;
import java.util.List;

// AdjList of Weighted Graph
public class GraphRep1 {

    class Pair{
        int node ;

        int weight;

        Pair(int n , int w){
            node = n;
            weight = w;

        }

        @Override
        public String toString() {
           return "(" +node +"," + weight + ")";
        }
    }

    int adjMatrix[][];

    List<List<Integer>> adjList;

    List<List<Pair>> adjListWithWeight;

    GraphRep1(int nodes){
        adjMatrix = new int[nodes][nodes];
        adjList = new ArrayList<>();
        for(int i =0; i<nodes;i++){
            adjList.add(new ArrayList<>());
            adjListWithWeight.add(new ArrayList<>());
        }
    }
    public void addEdgesWithWeightInList(int edges[][] , boolean isDirected) {
        for (int edge[] : edges) {
            int u = edge[0];
            int v = edge[1];
            int w =edge[2];
            // directed
            if (isDirected) {
                Pair pair = new Pair(v,w);
                adjListWithWeight.get(u).add(pair);
            } else {
                // undirected
                Pair pair1 = new Pair(v,w);
                Pair pair2 = new Pair(v,w);
                adjListWithWeight.get(u).add(pair1);
                adjListWithWeight.get(v).add(pair2);
            }

        }
    }
    public void printWeightedList(){
        for(int i =0; i<   adjListWithWeight.size();i++){
            System.out.print(i + "->");
            System.out.print("[");
            for(int j=0;j<   adjListWithWeight.get(i).size();j++){
                System.out.print(   adjListWithWeight.get(i).get(j));
                if(j!=    adjListWithWeight.get(i).size()-1){
                    System.out.print(", ");
                }
            }
            System.out.print("]");
            System.out.println();
        }
    }



    public static void main(String[] args) {

        int edges[][] = {{0,2 ,10},{0,1,20},{1,3,30}};
            int nodes = 4;
            System.out.println("Weighted Directed Graph");
        GraphRep1 graph = new GraphRep1(nodes);
        graph.addEdgesWithWeightInList(edges,false);
        graph.printWeightedList();
            System.out.println("weighted Undirected Graph");
            GraphRep1 graph1 = new GraphRep1(nodes);
            graph1.addEdgesWithWeightInList(edges,true);
            graph1.printWeightedList();



    }
}
