package ExceptionHandling;

public class ExceptionPropagation10 {

    public static void A(){
        try{
            B();
        }catch(ArithmeticException a){
            System.out.print("no can't be divide by 0");
        }
    }

    public static void C(){
        int c=10/0;
        System.out.print(c);
    }
    public static void B(){
        C();
    }
    public static void main(String[] as){
        A();
    }
}
