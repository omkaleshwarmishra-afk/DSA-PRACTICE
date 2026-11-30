package Stack;

import java.util.Stack;

public class stockspan {
    public static int[] stockSpan(int[] arr) {

        int n = arr.length;
        int[] ans = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            // Remove smaller or equal elements
            while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
                st.pop();
            }

            // Calculate span
            if (st.isEmpty()) {
                ans[i] = i + 1;
            } else {
                ans[i] = i - st.peek();
            }

            // Push current index
            st.push(i);
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] arr = {100, 80, 60, 70, 60, 75, 85};

        int[] result = stockSpan(arr);

        System.out.println("Stock Span:");

        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}
