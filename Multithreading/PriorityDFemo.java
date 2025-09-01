package Multithreading;

public class PriorityDFemo extends Thread{
    public void run(){
        System.out.print(" priority " + Thread.currentThread().getPriority());
    }
    public static void main(String[] as){
        PriorityDFemo t=new PriorityDFemo();
        t.setPriority(3);
        t.start();
    }
}
