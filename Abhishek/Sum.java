package Abhishek;

import java.util.Scanner;

public class Sum {
    public void add(int a,int b){
        int add=a+b;
        System.out.print("sum of two no:-" + add);
    }
    public void add(int c,int d,int e){
        int sum=c+d+e;
        System.out.print("sum of three no:-" + sum);
    }
  public static void main(String[] as){
      Scanner sc=new Scanner(System.in);
      System.out.print("enter a");
      int a=sc.nextInt();
      System.out.print("enter b");
      int b=sc.nextInt();
      System.out.print("enter c");
      int c=sc.nextInt();
      System.out.print("enter d");
      int d=sc.nextInt();
      System.out.print("enter e");
      int e=sc.nextInt();

      Sum s=new Sum();
      s.add(a,b);
      s.add(c,d,e);
  }
}
