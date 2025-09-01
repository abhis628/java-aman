package Abhishek;

public class Shape {
    public void shape(){
        System.out.println("this is a shape");
    }
}
class Squre extends Shape{
    public void shape(){
        System.out.println("this is squere");
    }
}
class tringle extends Squre{
    public void shape(){
        System.out.println("this is tringle");
    }
  public static void main(String[] as){
        Shape s=new Shape();
        Squre s1=new Squre();
        tringle t=new tringle();
         s.shape();
         s1.shape();
        t.shape();
  }
}
