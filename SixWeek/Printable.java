package SixWeek;

public interface Printable {
    void print();
}
class Inkjet implements Printable{
    public void print(){
        System.out.println("this printer is inkjet printer");
    }
}
class Laser implements Printable{
    public void print(){
        System.out.print("this printer is laser printer");
    }
  public static void main(String[] as){
        Inkjet I=new Inkjet();
        Laser L=new Laser();
        I.print();
        L.print();
  }
}
