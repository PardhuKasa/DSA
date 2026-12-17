package BasicMath;

import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number:");
        int num=sc.nextInt();
//        System.out.println(octal(num));
        int binary=0;
        int place=1;
        while(num>0){
            int rem=num%2;
            binary=binary+rem*place;
            place=place*10;
            num=num/2;
        }
        System.out.println("binary:"+binary);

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
