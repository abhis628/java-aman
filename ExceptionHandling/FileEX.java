package ExceptionHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;


public class FileEX {

    public static void main(String[] as){
        try {
            int a=0/100;
//            FileReader f = new FileReader("abc.txt");
            System.out.println(a);
            System.out.println("findin for file");
        }
        catch(ArithmeticException e){
            System.out.println("no not divid");
            System.out.println("thank for find");
        }
    }
}
