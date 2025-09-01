package ExceptionHandling;

public class FinakkyEx {
    public static void main(String[] as){
        try{
            int a=100/0;
            System.out.println(a);
        }catch(ArithmeticException e) {
            System.out.print("no con't be divide");
        }
        finally {
            System.out.print("thank foe cgding");
        }
    }
}
