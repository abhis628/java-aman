package EightWeek;

import java.util.Scanner;

public class Pooling {
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter first String:-");
        String str=sc.nextLine();
        System.out.print("enter second String:-");
        String str1=sc.nextLine();

        System.out.print("enter third string:-");
        String str2=sc.nextLine();
        System.out.print("enter fourth String:-");
        String str3=sc.nextLine();

        String s1=new String(str2);
        String s2=new String(str3);

        System.out.print("str==str1" + (str==str1));
        System.out.println("str==s1" + (str==s1));
        System.out.println("s1==s2" + (s1==s2));

        System.out.println("str.equal(str1)" + str.equals(str1));
        System.out.println("str.equals(s1)" + str.equals(s1));
        System.out.println("s1.equals(s2)" + s1.equals(s2));
    }
}
