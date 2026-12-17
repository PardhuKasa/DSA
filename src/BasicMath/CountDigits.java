package BasicMath;

import java.util.Scanner;
public class CountDigits {
    public static void main(String[] args) {
        int num;
        System.out.println("Enter a number: ");
        Scanner input = new Scanner(System.in);
        num = input.nextInt();
        int count=0;
        if(num==0){
            count=1;
        }
        else{
            while(num>0){
                num=num/10;
                count++;
            }
        }
        System.out.println("No of Digits:"+count);

    }
}