package Abhishek;

public class Animal {
    public void makesound(){
        System.out.print("animal sound");
    }
}
class Dog extends Animal{
    public void makesound(){
        System.out.println("dog barks");
    }
  public static void main(String[] as){
        Dog d=new Dog();
        d.makesound();
  }
}