
package BitManupulation;

public class SingleNumber2 {
    public static void main(String[] args) {

        int[] arr = {2, 2, 3, 2};

        int ones = 0;
        int twos = 0;

        for (int num : arr) {

            ones = (ones ^ num) & ~twos;

            twos = (twos ^ num) & ~ones;
        }

        System.out.println("Single Number: " + ones);
    }
}
