package Abhishek;

import java.util.Scanner;

public class MaxMini {
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter array size");
        int s=sc.nextInt();
        int[] arr=new int[s];
        System.out.println("enter elements:-");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int max=arr[0];
        int mini=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<mini){
                mini=arr[i];
            }
        }
        System.out.println("max value= " + max);
        System.out.println("mini value= " + mini);
    }
}
