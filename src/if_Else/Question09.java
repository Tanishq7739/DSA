package if_Else;

import java.util.Scanner;
//give a poin(x,y),write a program to find out if it lies in the 1st quadrant,2nd quadrant,3rd quadrant,4th quadrant,on the x-axis or at the origin.
public class Question09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x axis : ");
        int x =sc.nextInt();
        System.out.print("Enter y axis : ");
        int y = sc.nextInt();

        if (x==0 && y==0){
            System.out.println("lies in origin");
        } else if (y==0) {
            System.out.println("lies on x  axis ");
        } else if (x==0) {
            System.out.println("lies on y axis ");
        } else if (0<x && 0<y) {
            System.out.println("lies in 1st quadrant");
        } else if (0>x && 0<y) {
            System.out.println("lies in 2nd quadrant");
        } else if (0>x && 0>y) {
            System.out.println("lies in 3rd quadrant");
        } else if (0<x && 0>y) {
            System.out.println("lies in 4th quadrant");
        }
    }
}
