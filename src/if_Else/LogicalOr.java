package if_Else;

import java.util.Scanner;

//Take integer input and tell if it is divisible by 5 or 3
public class LogicalOr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        if ( num<=0 ){
            System.out.println("Enter positive integer");
        }else if(num%5==0 || num%3==0)
            System.out.println("number is divisible");
        else {
            System.out.println("Number is not divisible");
        }

    }
}
