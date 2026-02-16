package FiveWeek;

 class Hirarchy {
    void eat(){
        System.out.println("parent class ");
    }
}
class Dog1 extends Hirarchy{
    void run(){
        System.out.println("dog is running");
    }
}
class Bird extends Hirarchy{
    void fly(){

        System.out.println("bird is fly");
    }
  public static void main(String[] as){
        Hirarchy H=new Hirarchy();
        Dog1 D=new Dog1();
      Bird B=new Bird();
        H.eat();
        D.eat();
        D.run();
        B.eat();
        B.fly();

  }
}
