package if_Else;

import java.util.Scanner;

//write a code for profit and loss,how much loss or profit
public class Question04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the cost price : ");
        double cp = sc.nextDouble();
        System.out.print("Enter the selling price : ");
        double sp = sc.nextDouble();

        if (sp>cp){
            double amount = sp-cp;
            double percent = (amount/cp)*100;
            System.out.println("profit of : " +amount);
            System.out.println("profit of % : " +percent+ "%");
        } else if (cp>sp) {
            double loss = cp-sp;
            double pl = (loss/cp)*100;
            System.out.println("loss of : " +loss);
            System.out.println("loss of % : "+pl+"%");
        }else {
            System.out.print("no profit no loss");
        }
    }
}
