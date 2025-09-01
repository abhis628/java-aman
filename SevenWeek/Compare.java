package SevenWeek;

import java.util.Scanner;

public class Compare {

    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter first string:-");
        String str=sc.nextLine();
        System.out.print("enter second String:-");
        String str1=sc.nextLine();

        System.out.println(str.equals(str1));
        System.out.print(str.compareTo(str1));
    }
}
