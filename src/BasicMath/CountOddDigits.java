package BasicMath;

import java.util.Scanner;
public class CountOddDigits {
    public static void main(String[] args) {
        int num;
        System.out.println("Enter a number: ");
        Scanner input = new Scanner(System.in);
        num = Math.abs(input.nextInt());
        int count=0;
        while(num>0){
            int digit=num%10;
            if(digit%2!=0){
                count++;
            }
            num=num/10;
        }
        System.out.println("No of Digits:"+count);

    }
}