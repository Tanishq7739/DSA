package Loop;

import java.util.Scanner;

public class Question01 {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter what to print : ");
        String s = sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.println(s);

        }


    }


}

