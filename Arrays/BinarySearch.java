package Arrays;

import java.util.Scanner;

public class BinarySearch {
    public static int binarysearch(int[] arr,int target){
        int sp=0,ep=arr.length-1;
        while(sp<=ep){
            int mid=sp+(ep-sp)/2;
            if(arr[mid]==target){
              return mid;
            }else if(arr[mid]<target){
                sp=mid+1;
            }else{
                ep=mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter Array size:-");
        int s=sc.nextInt();
        int[] arr=new int[s];
        System.out.print("enter elements:-");
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("enter target:-");
        int target=sc.nextInt();

        int result=binarysearch(arr,target);
        if(result==-1){
            System.out.print("target not found");
        }else{
            System.out.print("target index:-" + result);
        }
    }

}
