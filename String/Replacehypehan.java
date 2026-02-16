package String;

import java.util.Scanner;

public class Replacehypehan {
    public static String replace(String str){
        str=str.toLowerCase();

        return str.replace(" ","-");
    }

    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter String:-");
        String str=sc.nextLine();
        String result=replace(str);
        System.out.print("after replacing " + result);

    }
}
