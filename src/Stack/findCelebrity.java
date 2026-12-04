package Stack;


import java.util.*;

class Main {

    public static int findCelebrity(int[][] M) {

        int n = M.length;

        if (n == 0) return -1;

        Deque<Integer> st = new ArrayDeque<>();

        // Step 1: Push all people into stack
        for (int i = 0; i < n; i++) {
            st.push(i);
        }

        // Step 2: Eliminate non-celebrities
        while (st.size() >= 2) {

            int a = st.pop();
            int b = st.pop();

            if (M[a][b] == 1) {
                // a knows b, so a cannot be celebrity
                st.push(b);
            }
            else {
                // a does not know b, so b cannot be celebrity
                st.push(a);
            }
        }

        // Step 3: Get potential celebrity
        int celebIndex = st.pop();

        // Step 4: Check if celebrity knows anyone
        for (int i = 0; i < n; i++) {
            if (M[celebIndex][i] == 1) {
                return -1;
            }
        }

        // Step 5: Check if everyone knows celebrity
        for (int i = 0; i < n; i++) {

            if (i != celebIndex && M[i][celebIndex] == 0) {
                return -1;
            }
        }

        return celebIndex;
    }

    public static void main(String[] args) {

        int[][] M = {
                {0, 1, 1},
                {0, 0, 1},
                {0, 0, 0}
        };

        System.out.println("Celebrity Index: " + findCelebrity(M));
    }
}
