package String;

import java.util.Scanner;

public class CamelCase {
    public static String iscamelcase(String str){
        String[] words=str.split("\\s+");
        String result="";
        for(int i=0;i<words.length;i++){
            String word=words[i];
            if(i==0){
                result+=word.toLowerCase();
            }else{
                char firstChar=Character.toUpperCase(word.charAt(0));
                String rest=word.substring(1).toLowerCase();
                result+=firstChar+rest;
            }
        }
        return result;
    }

    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter String:-");
        String str=sc.nextLine();

        String camelcase=iscamelcase(str);
        System.out.print("after converting camel case:- " + camelcase);
    }
}
