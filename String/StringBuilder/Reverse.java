package String.StringBuilder;

import java.util.Scanner;

public class Reverse {
    public static String reverse(String str){
        String[] words=str.split(" ");
        StringBuilder s=new StringBuilder(str);
        for(String word:words){
            StringBuilder reversed=new StringBuilder(word);
            reversed.reverse();
            s.append(reversed);
        }
        return s.toString().trim();
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter String:-");
        String str=sc.nextLine();
        String output=reverse(str);
        System.out.print(output);

    }
}
