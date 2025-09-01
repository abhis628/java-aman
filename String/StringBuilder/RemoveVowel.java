package String.StringBuilder;

import java.util.Scanner;

public class RemoveVowel {
    public static String removevowel(String str) {
        str = str.toLowerCase();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (!isVowel(ch)) {
                result.append(ch);
            }
        }
        return result.toString();
    }
   public static boolean isVowel(char ch){
        return (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u');
   }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter String:-");
        String str=sc.nextLine();

        String output=removevowel(str);
        System.out.print(output);
    }
}
