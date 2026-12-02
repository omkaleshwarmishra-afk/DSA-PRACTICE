
package Queue;

import java.util.*;

 class KnightMoves {

    public static int minStepToReachTarget(int knightPos[], int targetPos[], int n) {

        int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
        int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};

        int startX = knightPos[0] - 1;
        int startY = knightPos[1] - 1;

        int targetX = targetPos[0] - 1;
        int targetY = targetPos[1] - 1;

        Deque<int[]> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][n];

        q.offer(new int[]{startX, startY, 0});
        visited[startX][startY] = true;

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int oldX = curr[0];
            int oldY = curr[1];
            int oldSteps = curr[2];

            if (oldX == targetX && oldY == targetY) {
                return oldSteps;
            }

            for (int i = 0; i < 8; i++) {

                int newX = oldX + dx[i];
                int newY = oldY + dy[i];

                if (newX >= 0 && newX < n &&
                        newY >= 0 && newY < n &&
                        !visited[newX][newY]) {

                    visited[newX][newY] = true;

                    q.offer(new int[]{newX, newY, oldSteps + 1});
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int n = 6;

        int[] knightPos = {4, 5};
        int[] targetPos = {1, 1};

        System.out.println(
                "Minimum steps: " +
                        minStepToReachTarget(knightPos, targetPos, n)
        );
    }
}
