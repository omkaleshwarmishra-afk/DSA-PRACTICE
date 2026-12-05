
package BitManupulation;

public class minimumBitFlipTocConvertNumber {

    public static void main(String[] args) {

        int start = 10;
        int goal = 7;

        int xor = start ^ goal;

        int count = 0;

        while (xor > 0) {
            count += xor & 1;
            xor = xor >> 1;
        }

        System.out.println("Minimum Bit Flips: " + count);
    }
}
