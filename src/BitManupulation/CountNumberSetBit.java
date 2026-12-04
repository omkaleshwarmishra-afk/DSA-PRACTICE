package BitManupulation;

public class CountNumberSetBit {
    public static void main(String[] args) {

        int n = 16;

        int count =0;

        while(n>1){
            if(n%2 ==1){
               count += n&1;
               n=n>>1;
            }
            if(n==1){
                count++;
            }
        }

    }
}
