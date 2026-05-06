package Loop;
//Find AP
import java.util.Scanner;

public class Question06_02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        int a = 2;
        int d = 3;
        int i;
        for (i = 1; i <= n; i++) {
            System.out.println(a + "");

            a += d;
        }
    }
}
