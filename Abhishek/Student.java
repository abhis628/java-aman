package Abhishek;

public class Student {
    void print(String name,int age){
        System.out.println("name " + name + " " + age);
    }
    void print(String name, int age,String course){
        System.out.println("name " + name + "age " + age + "course " + course);
    }
    public static void main(String[] as){
     Student s=new Student();
     s.print("aman",20);
     s.print("abhishek",21,"bca");
    }
}
