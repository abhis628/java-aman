package Abhishek;

public class Calcu {

    void add(int a,int b){
        int c=a+b;
        System.out.println(c);
    }
    void add(int d,int e,int f){
        int g=d+e+f;
        System.out.print(g);
    }
    public static void main(String[] as){
        Calcu add=new Calcu();
        add.add(10,20);
        add.add(10,20,30);
    }
}
