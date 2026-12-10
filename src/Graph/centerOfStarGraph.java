
package Graph;

import java.util.HashMap;

class centerOfStarGraph {

    public int findCenter(int[][] edges) {

        HashMap<Integer, Integer> freqMap = new HashMap<>();

        for (int i = 0; i < edges.length; i++) {

            int v1 = edges[i][0];
            int v2 = edges[i][1];

            freqMap.put(v1, freqMap.getOrDefault(v1, 0) + 1);
            freqMap.put(v2, freqMap.getOrDefault(v2, 0) + 1);

            if (freqMap.get(v1) == edges.length) {
                return v1;
            }

            if (freqMap.get(v2) == edges.length) {
                return v2;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        centerOfStarGraph obj = new centerOfStarGraph();

        int[][] edges = {
                {1, 2},
                {2, 3},
                {4, 2}
        };

        System.out.println(obj.findCenter(edges));
    }
}




// we use frequency map