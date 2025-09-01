package ExceptionHandling;

import java.util.Scanner;

public class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String msg){
        super(msg);
    }
}
class Bank {
    private double balance;
    public Bank(double balance){
        this.balance=balance;
    }
    public void withdrawal(double amount) throws InsufficientBalanceException{
        if(balance<amount){
            throw new InsufficientBalanceException("Insuffcient balance");
        }
        balance=balance-amount;
        System.out.print("withdrawal amount:- " +amount);
    }

  public static void main(String[] as){
      Scanner sc=new Scanner(System.in);
      System.out.print("enter balance:-");
      double balance=sc.nextDouble();
      Bank s=new Bank(balance);

      try{
          System.out.print("enter amount:-");
          double amount=sc.nextDouble();
          s.withdrawal(amount);
      }catch(InsufficientBalanceException e){
          System.out.print(e.getMessage());
      }
  }
}