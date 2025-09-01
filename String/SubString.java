package String;

import java.util.Scanner;

public class SubString {
    public static void substring(String str){
        str=str.toLowerCase();
        int n=str.length();
        for(int i=0;i<=n;i++){
            for(int j=i+1;j<=n;j++){
                System.out.println(str.substring(i,j));
            }
        }
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter String:-");
        String str=sc.nextLine();
        substring(str);
    }
}
