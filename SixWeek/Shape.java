package SixWeek;

public interface Shape {
    void shape();
}
class Circle implements Shape{
    public void shape(){
        System.out.println("this class is circle");
    }
}
class Rectangle implements Shape{
    public void shape(){
        System.out.println("this class is rectangle");
    }
 public static void main(String[] as){
        Circle C=new Circle();
       Rectangle R=new Rectangle();
       C.shape();
       R.shape();

 }
}
