package String;

import java.util.Scanner;

public class Countvowel {
    public static int countvowel(String str){

        str=str.toLowerCase();
        int count=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter String:-");
        String str=sc.nextLine();

        int count=countvowel(str);
        System.out.print("vowel in string:- " + count);
    }
}
