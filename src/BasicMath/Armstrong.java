package BasicMath;

import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number:");
        int num=sc.nextInt();
        int temp=num,n=num;
        int result=0;
        int count=0;
        while(n>0){
            count++;
            n=n/10;
        }
        while (num > 0) {
            int rem=num%10;
            result = (int) (result + Math.pow(rem, count));
            num=num/10;
        }
        if(temp==result)
            System.out.println("Armstrong number");
        else
            System.out.println("Not Armstrong number");
    }
}
