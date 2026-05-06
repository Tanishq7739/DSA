package Loop;

import java.util.Scanner;

//print numbers from 'n' to 1.
public class Question04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number :");
        int n = sc.nextInt();
        int i;
        for (i=n;i>=1;i--){
            System.out.println(i);
        }
    }
}
