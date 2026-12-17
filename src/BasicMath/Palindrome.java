package BasicMath;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        int num;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number:");
        num=sc.nextInt();
        int original=num;
        int rev=0;
        while(num>0){
            int rem=num%10;
            rev=rev*10+rem;
            num=num/10;
        }
        System.out.println(rev);
        if(original==rev)
            System.out.println("BasicMath.Palindrome");
        else
            System.out.println("Not BasicMath.Palindrome");
    }
}
