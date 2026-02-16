package Abhishek;

import java.util.Scanner;

public class Book {
    String title;
    String author;
    int price;

    public Book(String title,String author,int price){
        this.title=title;
        this.author=author;
        this.price=250;
    }
    public Book(String title,String author){
        this.title=title;
        this.author=author;
    }
    public void display(){
        System.out.println("title= " + title);
        System.out.println("author= " + author);
        System.out.println("price= " + price);

    }
  public static void main(String[] as){
      Scanner sc=new Scanner(System.in);

      System.out.print("title");
      String title=sc.nextLine();
      System.out.print("author");
      String author=sc.nextLine();
      System.out.print("price");
      int price=sc.nextInt();
      Book s=new Book(title,author,price);
      s.display();
  }
}
