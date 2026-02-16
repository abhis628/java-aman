package Multithreading;

public class DeamonDemo extends Thread{
    public void run(){
        if(Thread.currentThread().isDaemon()){
            System.out.println("deamon thread running");
        }else {
            System.out.println("User thread rumming");
        }
    }
    public static void main(String[] as){
        DeamonDemo s=new DeamonDemo();
        DeamonDemo s1=new DeamonDemo();
        s.setDaemon(true);
        s.start();
        s1.setDaemon(true);
        s1.start();

    }
}
