package Abhishek;

import java.util.Scanner;

public class MoveZero {
    public static void movezero(int[] nums){
        int r=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                int tem=nums[i];
                nums[i]=nums[r];
                nums[r]=tem;
                r++;
            }
        }
        for(int i=0;i< nums.length;i++){
            System.out.print(nums[i]);
        }
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter array size:-");
        int s=sc.nextInt();

        int[] arr=new int[s];
        System.out.print("enter elements:-");
        for(int i=0;i<s;i++) {
            arr[i] = sc.nextInt();
        }
        movezero(arr);
    }
}
