package BitManupulation;

public class swapNumber {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        System.out.println("Before swapping:");
        System.out.println("a = " + a + ", b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After swapping:");
        System.out.println("a = " + a + ", b = " + b);
    }


}


// xor operator 5^5 = 0 , same number is always 0
// a = a^b   , b = a^b ,  a = a^b