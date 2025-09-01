package ExceptionHandling;

public class NullPointer13 {

    public static void main(String[] as){
        try{
            String s=null;
            System.out.print("String length " + s.length());
        }catch(NullPointerException e){
            System.out.print("String is null can't get length");
        }
    }
}
