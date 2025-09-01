package Abhishek;

import java.util.Scanner;

public class Exception {

    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a:-");
        int a=sc.nextInt();
        System.out.print("enter b:-");
        int b=sc.nextInt();
        try{
            int c=a/b;
            System.out.print(c);
        }catch(ArithmeticException e){
            System.out.print("a can't be devided by b");
        }
    }
}
