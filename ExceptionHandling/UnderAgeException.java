package ExceptionHandling;

import java.util.Scanner;

public class UnderAgeException extends Exception {
    public UnderAgeException(String msg){
        super(msg);
    }
}
 class Votingserivce{
    public void checkage(int age)throws UnderAgeException{
        if(age<18){
            throw new UnderAgeException("age must be 18+");
        }
        System.out.println("eligble to vote " + age);
    }
    public static void main(String[] as){
        Votingserivce sc=new Votingserivce();
        Scanner s=new Scanner(System.in);
        System.out.print("enter Age");
        int age=s.nextInt();
        try{
            sc.checkage(age);
        }catch(UnderAgeException e){
            System.out.print(e.getMessage());
        }
    }
}