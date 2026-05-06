import java.util.Scanner;
public class TCSnqt {
    public static void main(String[] args) {
        System.out.print("Enter the Amount : ");
        Scanner sc = new Scanner(System.in);
        //input
        double purchaseAmount = sc.nextDouble();
        double discount = 0;
        //condition
        if (purchaseAmount<=1000){
            discount=0.5;
        } else if (purchaseAmount<=2000) {
            discount=0.10;

        }else {
            discount =0.15;
        }
        //calculate final amount
        double finalAmount = purchaseAmount-(purchaseAmount*discount);
        //round to nearest whole number
        long roundAmount= Math.round(finalAmount);

        System.out.println(finalAmount);
    }
}
