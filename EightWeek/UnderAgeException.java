package EightWeek;

import java.util.Scanner;

public class UnderAgeException extends Exception{
    public UnderAgeException( String msg){
        super(msg);
    }
}
class Votingservice{
    public void check(int age)throws UnderAgeException{
        if(age<18){
            throw new UnderAgeException("you are not eligible to vote" + age);
        }else {
            System.out.println("you are eligible to vote " + age);
        }
    }
  public static void main(String[] a){
        Votingservice v=new Votingservice();
      Scanner sc=new Scanner(System.in);
      System.out.print("enter age");
      int age=sc.nextInt();
      try{
          v.check(age);
      }catch(UnderAgeException e){
          System.out.println(e.getMessage());
      }
  }
}