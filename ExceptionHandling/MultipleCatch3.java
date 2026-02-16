package ExceptionHandling;

import java.util.Scanner;

public class MultipleCatch3 {
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a:-");
        int a=sc.nextInt();
        System.out.print("enter b:-");
        int b=sc.nextInt();

        System.out.print("enter size:-");
        int s=sc.nextInt();
        int[] arr=new int[s];
        System.out.print("enter element:-");
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("enter index for accessing:-");
        int i=sc.nextInt();

        try{
            int c=a/b;
            System.out.print(c);
            System.out.print("acseesing index:-" +arr[i]);
        }catch(ArithmeticException e){
            System.out.print("a can't be devided by b");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.print("index can't be found");
        }
    }
}
