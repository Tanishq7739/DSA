package Loop;
//find AP
import java.util.Scanner;

public class Question06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        int i;
        //2,5,8,11,14.....
        for (i = 2; i <= 3 * n - 1; i += 3) {
            System.out.println(i);
        }
    }
}
