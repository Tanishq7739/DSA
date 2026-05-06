package if_Else;

import java.util.Scanner;

//Take 3 positive integer input and tell if they can be the sides of a triangle or not
public class LogicalOr02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st side : ");
        int a = sc.nextInt();
        System.out.print("Enter 2nd Side : ");
        int b = sc.nextInt();
        System.out.print("Enter 3rd side : ");
        int c = sc.nextInt();

        if (a+b>c && b+c>a && c+a>b){
            System.out.println("sides are valide");
        }else System.out.println("sides are invalid");
    }
}
