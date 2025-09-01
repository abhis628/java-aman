package SixWeek;

import java.util.Scanner;

public class Addition {
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter row size");
        int R=sc.nextInt();
        System.out.print("enter column size:-");
        int C=sc.nextInt();

        int[][] arr=new int[R][C];
        System.out.print("enter elements:-");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int add=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                add+=arr[i][j];
            }
        }
        System.out.println("addition of 2D matrix:- " + add);
    }
}
