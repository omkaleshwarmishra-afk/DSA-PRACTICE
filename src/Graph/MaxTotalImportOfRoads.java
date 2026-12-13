package Graph;


import java.util.*;
 class Main {
public long MaxTotalImportOfRoads (int n, int[][] roads) {

    // Find the degree
    long degree[] = new long[n];

    for (int edges[] : roads) {
        degree[edges[0]]++;
        degree[edges[1]]++;
    }

    Arrays.sort(degree);

    long res = 0;
    long len = 1;

    for (int i = 0; i < n; i++) {
        res = res + len * degree[i];
        len++;
    }

    return res;
}

public static void main(String[] args) {

    Main obj = new Main();

    int n = 5;

    int[][] roads = {
            {0, 1},
            {1, 2},
            {2, 3},
            {0, 2},
            {1, 3},
            {2, 4}
    };

    long result = obj.MaxTotalImportOfRoads (n, roads);

    System.out.println("Maximum Importance: " + result);
}
}