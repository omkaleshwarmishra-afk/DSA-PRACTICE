package BitManupulation;

public class SingleNumber1 {
    public static void main(String[] args) {

        int[] arr = {2, 2, 1, 4, 4};

        int ans = 0;

        for (int i = 0; i < arr.length; i++) {
            ans = ans ^ arr[i];
        }

        System.out.println("Single Number: " + ans);
    }
}