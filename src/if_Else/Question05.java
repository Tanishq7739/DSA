package if_Else;
//Take positive integer input and tell if it is four digit number or not
import java.util.Scanner;

public class Question05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        if (n<0){
            System.out.println("Enter 4 digit positive value");
        } else if (n>=1000 && n<=9999){
            System.out.println("number not 4 digit");
        }else {
            System.out.println("number is not 4 digit");
        }

    }
}
