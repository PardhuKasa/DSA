package BasicMath;

import java.util.Scanner;
public class ReverseNum {
    public static void main(String[] args) {
        int num;
        System.out.println("Enter Number");
        Scanner sc=new Scanner(System.in);
        num=Math.abs(sc.nextInt());
        int rev=0;
        while(num>0){
            int rem=num%10;
            rev=rev*10+rem;
            num=num/10;
        }
        System.out.println("Reverse Number:"+rev);
    }
}
