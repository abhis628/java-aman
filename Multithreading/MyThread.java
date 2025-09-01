package Multithreading;

public class MyThread extends Thread{
    public void run(){
        System.out.printf("thrrad is running");
    }
    public static void main(String[] as){
        MyThread s=new MyThread();
        s.start();
    }
}
