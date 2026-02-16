package String;

import java.util.Scanner;

public class PalindromString {
    public static boolean ispalindrom(String str){
        str=str.toLowerCase();
        int sp=0;
        int ep=str.length()-1;
        while(sp<=ep){
         if(str.charAt(sp)!=str.charAt(ep)){
             return false;
         }
         sp++;
         ep--;
        }
        return true;
    }

    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter String:-");
        String str=sc.nextLine();
         boolean palindrom=ispalindrom(str);
         System.out.print("is palindrom:- " + palindrom);
    }
}
