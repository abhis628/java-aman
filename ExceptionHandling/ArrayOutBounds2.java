package ExceptionHandling;

import java.util.Scanner;

public class ArrayOutBounds2 {
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size");
        int s=sc.nextInt();
        int[] arr=new int[s];
        System.out.print("enter elements:-");
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("enter index:-");
        int i=sc.nextInt();
        try{
            System.out.print("accessing index:-" + arr[i]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.print("no not found at index" + i);
        }
    }
}
