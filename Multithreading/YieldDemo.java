package Multithreading;

public class YieldDemo extends Thread {
    public void run(){
        for(int i=1;i<=3;i++){
            System.out.println(Thread.currentThread().getName() + " " + i);
            Thread.yield();
        }
    }
    public static void main(String[] as){
        YieldDemo s=new YieldDemo();
        YieldDemo s1=new YieldDemo();
        s.start();
        s1.start();

    }
}
