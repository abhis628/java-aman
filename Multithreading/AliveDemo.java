package Multithreading;

public class AliveDemo extends Thread{
    public void run(){
        System.out.print("thread is running...");
    }
    public static void main(String[] as){
        AliveDemo t=new AliveDemo();
        System.out.println(t.isAlive());
        t.start();
        System.out.println(t.isAlive());
    }
}
