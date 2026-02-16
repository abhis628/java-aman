package ExceptionHandling;

import java.io.FileReader;
import java.io.IOException;

public class Test {
    public static void readfile() throws IOException{
        FileReader s=new FileReader("abc.txt");
    }
    public static void main(String[] as){
       try{
           readfile();
       }catch(IOException e){
           System.out.print("file not found");
       }
    }
}
