package ExceptionHandling;

import java.util.Scanner;

public class NeasteDTryCatchEX {

    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter string:-");
        String str=sc.nextLine();

        System.out.print("enter a:-");
        int a=sc.nextInt();
        System.out.print("enter b:-");
        int b=sc.nextInt();

        try{
            int num=Integer.parseInt(str);
            System.out.print(num);
            try{
                int c=a/b;
                System.out.print(c);
            }catch(ArithmeticException e){
                System.out.println("a can't be divided by b");
            }
        }catch(NumberFormatException d){
            System.out.println("invalid input,not a valid integer");
        }
    }
}
