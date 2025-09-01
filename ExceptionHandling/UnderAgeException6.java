package ExceptionHandling;

import java.util.Scanner;

public class UnderAgeException6 extends Exception {
    public UnderAgeException6(String msg){
        super(msg);
    }
}
class VotingServic{
    public void Checkage(int age) throws UnderAgeException6{
        if(age<18){
            throw new UnderAgeException6("age must be 18+ to eligible to vote");
        }
        System.out.print("you are eligible to vote" + age);
    }
    public static void main(String[] as){
        VotingServic s=new VotingServic();
        Scanner sc=new Scanner(System.in);

        System.out.print("enter age:-");
        int age=sc.nextInt();
        try{
            s.Checkage(age);
        }catch(UnderAgeException6 e){
            System.out.print(e.getMessage());
        }
    }
}
