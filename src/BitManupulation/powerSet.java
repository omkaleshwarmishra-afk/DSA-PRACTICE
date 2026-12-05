
package BitManupulation;

public class powerSet {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3};
        int n = arr.length;

        int total = 1 << n;

        for (int i = 0; i < total; i++) {

            System.out.print("{ ");

            for (int j = 0; j < n; j++) {

                if ((i & (1 << j)) != 0) {
                    System.out.print(arr[j] + " ");
                }
            }

            System.out.println("}");
        }
    }
}
