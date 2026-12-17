package BasicMath;

import java.util.Scanner;

public class PrimeOrNot {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num:");
        int num=sc.nextInt();
        int i;
        for(i=2;i<num;i++){
            if(num%i==0)
                break;
        }
        if(i==num){
            System.out.println("Prime number");
        }
        else {
            System.out.println("not Primenumber");
        }





    }
}
