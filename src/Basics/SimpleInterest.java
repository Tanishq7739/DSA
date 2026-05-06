package Basics;

import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principle : ");
        double p = sc.nextDouble();
        System.out.print("Enter Rate : ");
        double r = sc.nextDouble();
        System.out.print("Enter Time : ");
        double t = sc.nextDouble();

        double num = (p*r*t)/100.0;

        System.out.println("Total Interest : "+num);
    }
}
