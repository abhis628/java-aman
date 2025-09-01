package NineWeek;

public class TwoThread extends Thread{
    public void run(){
        System.out.println("thread....");
    }
}
class TwoThreads implements Runnable{
    public void run(){
        System.out.println("runnable...");
    }
  public static void main(String[] as){
        TwoThread t=new TwoThread();
        t.start();
        TwoThreads t1=new TwoThreads();
        t1.run();
  }
}