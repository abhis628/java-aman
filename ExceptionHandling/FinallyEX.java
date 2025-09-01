package ExceptionHandling;

import java.util.Scanner;

public class FinallyEX {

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
            System.out.print("a can't be divided by b");
        }finally {
            System.out.println("Exception complited");
        }
    }
}
