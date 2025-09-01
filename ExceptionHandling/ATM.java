package ExceptionHandling;

public class ATM {
    public void withdraw(int amount){
        if(amount<0){
            throw new IllegalArgumentException("amount can't be nagative");
        }
        System.out.println("withdrow " + amount);
    }
    public static void main(String[] as){
        ATM sc=new ATM();
        sc.withdraw(500);

    }
}
