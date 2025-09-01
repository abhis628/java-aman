package SevenWeek;

import java.util.Scanner;

public class Reverse {
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter your string:-");
        String str=sc.nextLine();
        StringBuilder s=new StringBuilder(str);
        s.reverse();
        System.out.print(s);
    }
}
