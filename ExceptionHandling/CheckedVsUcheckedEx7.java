package ExceptionHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class CheckedVsUcheckedEx7 {
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a:-");
        int a=sc.nextInt();
        System.out.print("enter b:-");
        int b=sc.nextInt();
        try {
            FileReader s = new FileReader("bipin.txt");
            System.out.println("file open succseccfully");
        }catch(FileNotFoundException e){
            System.out.println("file not open");
        }

        try{
            int c=a/b;
            System.out.println(c);
        }catch(ArithmeticException e){
            System.out.print("a can't be divided by b");
        }
    }
}
