package ExceptionHandling;

public class ReThrowEx11 {

    public static void A() throws Exception{
        try{
            B();
        }catch(Exception e){
            System.out.println("Exception caugth in main " + e.getMessage());
        }
    }
    public static void B() throws Exception{
        throw new Exception("somthing went worng");
    }
  public static void main(String[] as){
        try{
            A();
        }
        catch(Exception s){
            System.out.print("Exception caugth in main "  + s.getMessage());
        }
  }
}
