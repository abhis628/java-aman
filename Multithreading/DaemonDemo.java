package Multithreading;

public class DaemonDemo extends Thread {

    public void run(){
      if(Thread.currentThread().isDaemon()){
          System.out.println("Daemon thread");
      }else{
          System.out.println("user thread");
      }
    }
    public static void main(String[] as){
        DaemonDemo s=new DaemonDemo();
        DaemonDemo s1=new DaemonDemo();

       s.setDaemon(false);
         s.start();
        s1.setDaemon(true);
         s1.start();
    }
}



