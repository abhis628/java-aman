package String;

import java.util.Scanner;

public class Characterfrequency {
    public static void frequency(String str ){
    str=str.toLowerCase();
     int[] freq=new int[26];

     for(char ch:str.toCharArray()){
         if(Character.isLetter(ch)){
             freq[ch-'a']++;
         }
     }
     for(int i=0;i<26;i++){
         if(freq[i]>0){
             System.out.println((char)(i+'a') + ":" + freq[i]);
         }
     }
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter string:-");
        String str=sc.nextLine();
        frequency(str);
    }
}
