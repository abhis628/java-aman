package ExceptionHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class ThrowsEx9 {
    public static void readfile(String file) throws FileNotFoundException {
        FileReader sc=new FileReader(file);
        System.out.println("file open successfully " + file);
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter file name:-");
        String file=sc.nextLine();
        try{
            readfile(file);
        }catch(FileNotFoundException e){
            System.out.println("file not open " + file);
        }
    }
}
