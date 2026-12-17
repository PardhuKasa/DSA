package Arrays;

import java.util.Scanner;

public class UniqueNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n:");
        int n=sc.nextInt();
        int []arr=new int[n];
        System.out.println("Enter Array Elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(uniqueNumber(arr));

    }

    static int uniqueNumber(int[] arr) {
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    arr[i]=-1;
                    arr[j]=-1;
                }
            }
        }
        for (int j : arr) {
            if (j != -1) {
                return j;
            }
        }
        return 0;
    }
}
