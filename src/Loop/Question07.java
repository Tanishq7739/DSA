package Loop;

import java.util.Scanner;

public class Question07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number :");
        int n = sc.nextInt();
        int a = 99;
        int d = 4;

        int i;
        for (i = 1; i >= n; i--) {
            System.out.println(a);
            a -= d;
        }
    }
}
