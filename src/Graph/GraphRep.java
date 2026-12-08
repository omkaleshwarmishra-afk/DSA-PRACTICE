package Graph;

public class GraphRep {

    int adjMatrix[][];

    GraphRep(int nodes){
        adjMatrix = new int[nodes][nodes];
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
    public  void printMatrix(){
        for(int i =0; i<adjMatrix.length; i++){
            for(int j  = 0; j<adjMatrix[i].length;j++){
                System.out.print(adjMatrix[i][j] + ",");
            }
            System.out.println();
        }

    }

        public static void main(String[] args) {

        int edges[][] = {{0,2},{0,1},{1,2}};
        int nodes = 4;
        GraphRep graph = new GraphRep(nodes);
        graph.addEdgesInMatrix(edges,false);
        graph.printMatrix();

        }

        }

