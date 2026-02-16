package SevenWeek;

import java.util.*;

public class Operation {
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        ArrayList<String> str=new ArrayList<>();
        System.out.print("enter string");
        for(int i=0;i<3;i++) {
            String name = sc.nextLine();
            str.add(name);
        }
        System.out.print(str);
        str.remove(2);
        System.out.println(str);
        str.set(1,"Aditya");
        System.out.print(str);
    }
}
