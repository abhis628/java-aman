package String;

import java.util.Scanner;

public class toggelcase {
    public static String togglecase(String str){
        String result="";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);

            if(Character.isUpperCase(ch)){
                result+=Character.toLowerCase(ch);
            }else if(Character.isLowerCase(ch)){
                result+=Character.toUpperCase(ch);
            }else{
                result+=ch;
            }
        }
      return result;
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter String:-");
        String str=sc.nextLine();
       String toggle=togglecase(str);
       System.out.print("toggle case:- " + toggle);
    }
}
