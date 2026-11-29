package Stack;
import java.util.*;

public class DailyTemperature {

    public static int[] dailyTemperatures(int[] temperatures) {

        int n = temperatures.length;
        int[] ans = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                    temperatures[i] > temperatures[st.peek()]) {

                int prev = st.pop();
                ans[prev] = i - prev;
            }

            st.push(i);
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};

        int[] result = dailyTemperatures(temperatures);

        System.out.println(Arrays.toString(result));
    }
}