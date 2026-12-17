package BasicMath;

import java.util.Scanner;

public class LCM {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a and b:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int max=Integer.max(a,b);
        int lcm;
        while(true){
            if(max%a==0 && max%b==0){
                lcm=max;
                break;
            }
            max++;
        }
        System.out.println("Lcm:"+lcm);



    }
}
