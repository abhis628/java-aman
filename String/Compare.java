package String;

import java.util.Scanner;

public class Compare {
    public static boolean iscompare(String str,String str1){
        return str.equalsIgnoreCase(str1);
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter String:-");
        String str=sc.nextLine();
        System.out.print("enter second String:-");
        String str1=sc.nextLine();
        boolean result=iscompare(str,str1);
        System.out.print("result:- " + result);
    }
}
