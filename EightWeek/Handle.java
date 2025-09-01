package EightWeek;

import java.util.Scanner;

public class Handle {
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a:-");
        int a=sc.nextInt();
        System.out.print("enter b:-");
        int b=sc.nextInt();

        int[] arr=new int[5];
        System.out.print("enter elements:-");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        try{
            int c=a/b;
            System.out.println(c);
            System.out.println("array index " + arr[10]);
        } catch(ArithmeticException e){
            System.out.println("a can't be diveded by b");
        }catch(ArrayIndexOutOfBoundsException d){
            System.out.println("can't be found index");
        }
    }
}
