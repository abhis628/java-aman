package String;

import java.util.Scanner;

public class Stringrotation {
    public static boolean isrotation(String str,String str1){
        str=str.toLowerCase();
        str1=str1.toLowerCase();

        String conected=str+str;
        return conected.contains(str1);
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter String:-");
        String str=sc.nextLine();
        System.out.print("enter second String:-");
        String str1=sc.nextLine();
        boolean result=isrotation(str,str1);
        System.out.print("result " + result);
    }
}
