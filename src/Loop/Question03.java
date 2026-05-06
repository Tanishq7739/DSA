package Loop;
//Print all odd number divisible by 3 from 01 to 100
import java.util.Scanner;

public class Question03 {
    public static void main(String[] args) {

        int i;
        for (i=1;i<=100;i++){
            if (i%3==0 && i%2!=0){
                System.out.println(i);
            }
        }
    }
}
