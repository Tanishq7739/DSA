package if_Else;

import java.util.Scanner;

//Take lenght and breadth of reactangle as input and write a program to find whether the area of reactangle is greater then its perimeter
public class Question08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length : ");
        int l = sc.nextInt();
        System.out.print("Enter breadth : ");
        int b = sc.nextInt();

        int a = l*b;
        int p = 2*(l+b);
        if (a>p){
            System.out.println("area of rectangle is greater");
        }else System.out.println("area of rectangle is not greater");
    }
}
