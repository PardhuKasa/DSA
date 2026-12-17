package BasicMath;

import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        int num;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Binary Number:");
        num=sc.nextInt();
        int decimal=0;
        int base=1;
        while(num>0){
            int rem=num%10;
            decimal+=rem*base;
            base=base*2;
            num=num/10;
        }
        System.out.println("Decimal:"+decimal);
        int octal=octal(decimal);
        System.out.println("Octal:"+octal);
    }



    static int octal(int num){
        int octal=0;
        int place=1;
        while(num>0){
            int rem=num%8;
            octal=octal+rem*place;
            place=place*10;
            num=num/8;
        }
        return octal;
    }

}
