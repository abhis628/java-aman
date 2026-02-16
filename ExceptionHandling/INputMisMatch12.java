package ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class INputMisMatch12 {

    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        try {
            System.out.print("enter no");
            int no = sc.nextInt();
        }catch(InputMismatchException e){
            System.out.print("InputMisMatchException");
        }
    }
}
