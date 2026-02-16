package String;

import java.util.Scanner;

public class Countword {
    public static int countword(String str){
        int count=0;
       boolean isword=false;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch!=' '&&!isword){
                isword=true;
                count++;
            }else if(ch==' '){
                isword=false;
            }
        }
        return count;
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter String:-");
        String str=sc.nextLine();

        int result=countword(str);
        System.out.print("count of word:- " + result);
    }
}
