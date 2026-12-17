package Arrays;

import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n:");
        int n=sc.nextInt();
        int []arr=new int[n];
        System.out.println("Enter Array Elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Second largest:"+findSecondMax(arr,n));
    }

    static int findSecondMax(int[] arr,int n){
        int max=findMax(arr,n);
        for(int i=0;i<n;i++){
            if(arr[i]==max)
                arr[i]=Integer.MIN_VALUE;
        }
        int secondMax = findMax(arr,n);
        return secondMax;
    }

    static int findMax(int[] arr,int n){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>max)
                max=arr[i];
        }
        return max;
    }
}
