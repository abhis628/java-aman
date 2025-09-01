package Abhishek;

import java.util.Scanner;

public class Reverse {
    public static String reverse(String str){
        char[] chars=str.toCharArray();
        int sp=0;
        int ep=chars.length-1;
        while(sp<ep){
            char temp=chars[sp];
            chars[sp]=chars[ep];
            chars[ep]=temp;
            sp++;
            ep--;
        }
        return new String(chars);
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter String:-");
        String str=sc.nextLine();
        String result=reverse(str);
        System.out.print("after reverse-" + result);
    }
}
