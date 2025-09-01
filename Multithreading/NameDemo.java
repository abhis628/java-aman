package Multithreading;

public class NameDemo extends Thread{
    public void run(){
        System.out.println(Thread.currentThread().getName());
    }
    public static void main(String[] as){
        NameDemo t=new NameDemo();
        t.setName("Abhishek");
        t.start();
    }
}
