package SixWeek;

import java.util.Scanner;

public class Array {
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter array size:-");
        int s=sc.nextInt();
        int[] arr=new int[s];
        System.out.print("enter array elements:-");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("array elements:-");
        for(int num:arr){
            System.out.print(num);
        }
    }
}
