import java.util.Scanner;

public class FindingRadius {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("inter the number : ");
        double r = sc.nextDouble();
        double y = 3.14*r*r;
        System.out.println("Area of circle: 3"+y);
    }
}
