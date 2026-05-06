package if_Else.Ternary_Operator;

import java.util.Scanner;

// take 3 positive integers input and print the greatest of them
public class Question01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println((a >b)? ((a >c) ? a :c) : ((b>c) ? b:c));
    }
}
