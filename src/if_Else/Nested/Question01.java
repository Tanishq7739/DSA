package if_Else.Nested;
// take 3 positive integers input and print the greatest of them
import java.util.Scanner;

public class Question01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int a = sc.nextInt();
        System.out.print("Enter 2nd number : ");
        int b = sc.nextInt();
        System.out.print("Enter 3rd number : ");
        int c = sc.nextInt();

        if (a>b){
            if (a>c){
                System.out.println(a);
            }
            else System.out.println(c);
        } else if (b>a) {
            if(b>c){
                System.out.println(b);
            }else System.out.println(c);
        }
    }
}
