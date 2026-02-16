package EightWeek;

import java.util.Scanner;

public class Sb {
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter String:-");
        String str=sc.nextLine();

        StringBuffer sb=new StringBuffer(str);

        System.out.print("enter new String:-");
        String str2=sc.nextLine();
        sb.append(str2);
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);
    }
}
