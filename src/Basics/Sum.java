package Basics;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("First number : ");
        int a = sc.nextInt();
        System.out.print("second number : ");
        int b = sc.nextInt();
        System.out.print("third number : ");
        int c = sc.nextInt();

        int add = a+b+c;
        System.out.print("Sum of three number : "+add);
    }
}
