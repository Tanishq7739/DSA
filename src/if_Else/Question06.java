package if_Else;
//Take integer and tell if its magnitude is smaller than 69 or not.
import java.util.Scanner;

public class Question06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int magnitude;
        if (num<0){
            magnitude=-num;
        }else {
            magnitude=num;
        }
        if (magnitude<69){
            System.out.println("Magnitude is smaller than 69");
        }else {
            System.out.println("magnitude is bigger thean 69");
        }
    }
}
