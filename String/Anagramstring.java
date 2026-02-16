package String;

import java.util.Arrays;
import java.util.Scanner;

public class Anagramstring {
    public static boolean isanagram(String str1,String str2){
      str1= str1.toLowerCase();
      str2=str2.toLowerCase();

              if(str1.length()!=str2.length()){
                  return false;
              }
      char[] arr1=str1.toCharArray();
      char[] arr2=str2.toCharArray();

      Arrays.sort(arr1);
        Arrays.sort(arr2);

      return Arrays.equals(arr1,arr2);
    }

    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter String:-");
        String str=sc.nextLine();
        System.out.print("enter second string:-");
        String str2=sc.nextLine();

        boolean Anagram=isanagram(str,str2);
        System.out.print("is anagram:- " + Anagram);
    }
}
