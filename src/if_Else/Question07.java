package if_Else;

import java.util.Scanner;

public class Question07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        if (num%5==0 && num%3==0) {
            System.out.println("Number is divisble by 5 and 3 both");
        }
        else if (num%3 ==0 ) {
            System.out.println("Number is divisble by 3");
        }
        else if (num%5==0){
            System.out.println("Number is divisble by 5");
        }else  {
            System.out.println("NUmber is divisible by 5 or 3 ");

        }

    }
}
