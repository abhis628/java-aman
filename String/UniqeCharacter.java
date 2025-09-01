package String;

import java.util.Scanner;

public class UniqeCharacter {
    public static boolean isuniquecharcater(String str){


        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<str.length();j++){
                if(str.charAt(i)==str.charAt(j)){
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter String:-");
        String str=sc.nextLine();
        boolean result=isuniquecharcater(str);
        System.out.print("is unique charcater:-" + result);
    }
}
