package BasicMath;

import java.util.Scanner;

public class PrimeUptoN {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num:");
        int num=sc.nextInt();
        System.out.println("Prime numbers upto "+num+":");
        int i=2;
        while(i<=num){
            int j;
            for(j=2;j<i;j++){
                if(i%j==0)
                    break;
            }
            if(j==i){
                System.out.print(j+" ");
            }
            i++;
        }
    }
}
