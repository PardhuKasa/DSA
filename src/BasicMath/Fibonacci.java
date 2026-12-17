package BasicMath;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no terms:");
        int num=sc.nextInt();
        int a=0,b=1;
        if(num >= 1)
            System.out.print(a + " ");
        if (num >= 2)
            System.out.print(b + " ");
        for(int i=2;i<num;i++){
            int sum=a+b;
            System.out.print(sum+" ");
            a=b;
            b=sum;
        }
    }
}
