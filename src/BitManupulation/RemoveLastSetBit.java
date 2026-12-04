package BitManupulation;

public class RemoveLastSetBit {
    public static void main(String[] args) {
        int n =13;

        int result = n & (n - 1) ;

        System.out.println(result);

    }
}
