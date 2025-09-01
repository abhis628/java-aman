package ExceptionHandling;

public class ExceptionEX {

    public static void main(String[] as){
        try {
            int a = 100, b = 0;
            int c = a / b;
            System.out.print(c);
        }
        catch(ArithmeticException c) {
            System.out.print("a can't divided by b");
        }
    }
}
