package BitManupulation;

public class checkIthBitIsSetOrNot {

    public static void main(String[] args) {

        int m = 13;
        int i =1;


        if((m & (1<< i)) !=0){
            System.out.println("true");
        }
        else{
            System.out.println( "false");
        }

    }

}
