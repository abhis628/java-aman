package Abhishek;

import java.util.ArrayList;
import java.util.Scanner;

public class Students {
    String name;
    int roll;
    float mark;
    public Students(String name,int roll,float mark){
        this.name=name;
        this.roll=roll;
        this.mark=mark;
    }
    public void display(){
        System.out.println("student name= " + name);
        System.out.println("student roll= " +roll);
        System.out.println("student mark= " + mark);
    }

    public static void main(String[] as){
        Scanner sc=new Scanner(System.in );
        String name;
        int roll;
        float mark;
        System.out.println("enter student name:-");
        name=sc.nextLine();
        System.out.println("enter student roll:-");
        roll=sc.nextInt();
        System.out.println("enter mark");
        mark=sc.nextFloat();

        Students s=new Students(name,roll,mark);
         s.display();

    }
}
