package SixWeek;

import java.util.Scanner;

public class Binary {
    public static int  binary(int[] arr,int target){
        int sp=0;int ep=arr.length-1;
        while(sp<ep){
            int mid=(ep+sp)/2;
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]>target){
                sp=mid+1;
            }else{
                ep=mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter array size:-");
        int s=sc.nextInt();
        int[] arr=new int[s];

        System.out.print("enter elements:-");
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("enter target:-");
        int target=sc.nextInt();
        int result=binary(arr,target);
        System.out.print("target found at index:- " + result);
    }
}
