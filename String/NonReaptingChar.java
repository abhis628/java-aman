package String;

import java.util.Scanner;

public class NonReaptingChar {
    public static char nonreaptingchar(String str){
        int[] freq=new int[256];

        for(int i=0;i<str.length();i++){
            freq[str.charAt(i)]++;
        }
        for(int i=0;i<str.length();i++){
            if(freq[str.charAt(i)]==1){
                return str.charAt(i);
            }
        }
        return '\0';
    }

    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter String:-");
        String str=sc.nextLine();

        char result=nonreaptingchar(str);
        System.out.print("non reapting first character:-" + result);
    }
}
