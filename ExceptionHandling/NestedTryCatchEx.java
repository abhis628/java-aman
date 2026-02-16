package ExceptionHandling;

public class NestedTryCatchEx {
    public static void main(String[] as){
        try{
            int a=0/100;
            System.out.println(a);
            try{
                int c=100/0;
                System.out.println(c);
            }catch(ArithmeticException e){
                    System.out.println("100 can't be divided");
            }
        }catch(ArithmeticException a){
            System.out.println("100 can't be divided by 0");
        }
    }
}
