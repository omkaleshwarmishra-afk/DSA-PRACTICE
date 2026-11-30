package Stack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class nextgreaternode {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static int[] nextLargerNodes(ListNode head) {

        ArrayList<Integer> list = new ArrayList<>();

        // Store linked list values
        while (head != null) {
            list.add(head.val);
            head = head.next;
        }

        int n = list.size();

        int[] ans = new int[n];

        Stack<Integer> st = new Stack<>();

        // Traverse array
        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                    list.get(i) > list.get(st.peek())) {

                int index = st.pop();

                ans[index] = list.get(i);
            }

            st.push(i);
        }

        return ans;
    }

    public static void main(String[] args) {

        ListNode head = new ListNode(2);
        head.next = new ListNode(1);
        head.next.next = new ListNode(5);

        int[] result = nextLargerNodes(head);

        System.out.println(Arrays.toString(result));
    }
}
