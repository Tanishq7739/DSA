package Basics;

public class TypeCasting {
    public static void main(String[] args) {
        char ch ='A';
        int x = ch; //implicit typecasting
        System.out.println(x);

        char ta = 'a';
        int n = (int)ta; //explicit typecating
        System.out.println(n);

        char ay = '3';
        System.out.println((int)ay);

        //for finding any number of ascii value
        char an = 'b';
        System.out.println(an+0);

        //Integer to character
         int i = 65;
         char ts = (char) i;
        System.out.println(ts);


    }

}
