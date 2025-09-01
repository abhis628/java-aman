package ExceptionHandling;

import java.util.Scanner;

public class ThrowEx8 {
    public void check(int no){
        if(no<0){
            throw new IllegalArgumentException("no must be positive");
        }
        System.out.println("positive no " + no);
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter no");
        int no=sc.nextInt();

        ThrowEx8 s=new ThrowEx8();
        try{
            s.check(no);
        }catch(IllegalArgumentException e){
            System.out.println("number must be positve");
        }

    }
}
