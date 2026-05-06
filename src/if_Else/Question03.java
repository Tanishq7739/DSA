package if_Else;
//Take real number input and check if it is an integer or not
import java.util.Scanner;

public class Question03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number : ");
        double n = sc.nextDouble();
        int x = (int) n;
        if (n-x==0){
            System.out.println("is an integer");
        }else System.out.println("not an integer");

    }
}
