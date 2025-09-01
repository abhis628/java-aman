package Multithreading;

public class MYRunnable implements Runnable{
      public void run(){
          System.out.print("Threadf is runnable condition");
      }
    public static void main(String[] as){
        MYRunnable s=new MYRunnable();
        Thread s1=new Thread(s);
        s1.start();
    }
}
