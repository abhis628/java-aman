package String;

import java.util.*;

public class RemoveDuplicate {
    public static String removeduplicate(String str){
        String result="";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);

            if(result.indexOf(ch)==-1){
                result+=ch;
            }
        }
        return result;
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter string:-");
        String str=sc.nextLine();

        String Removeduplicate=removeduplicate(str);
        System.out.print("after removing duplicate:- " + Removeduplicate);
    }
}
