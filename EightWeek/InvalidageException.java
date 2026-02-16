package EightWeek;

public class InvalidageException extends Exception{
    public InvalidageException(String msg){
        super(msg);
    }
}
class VotingSystem{
    public void invalidAge(int age)throws InterruptedException{
        if(age<18){
            throw new InterruptedException("age must be above 18+");
        }else{
            System.out.print("you are eligible for vote:-" + age);
        }
    }
  public static void main(String[] as){
        VotingSystem v=new VotingSystem();
        try{
            v.invalidAge(20);
        }catch (InterruptedException e){
            System.out.print(e.getMessage());
        }
  }
}