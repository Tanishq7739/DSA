package if_Else;

import java.util.Scanner;

//Take positive integer input and tell if it divisible by 5 or not.
public class Question01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();

        if (num%5==0){
            System.out.println("number is divisible by 5");
        }
        else System.out.println("number is not divisible");
    }
}
