package Loop;
// write the program for printing odd number from n to n and divisible by 3
import java.util.Scanner;

public class Question05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("from number : ");
        int n =sc.nextInt();
        System.out.print("To number :");
        int p = sc.nextInt();
        int i ;
        for (i=n;i<=p;i++){
            if (i%2 !=0 && i%3 ==0){
                System.out.println("odd number is : "+i);
            }

        }
    }
}
