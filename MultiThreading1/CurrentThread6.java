package MultiThreading1;

public class CurrentThread6 implements Runnable{
    public void run(){
        System.out.println("runnable in : " + Thread.currentThread().getName());
    }
    public static void main(String[] as){
        CurrentThread6 s=new CurrentThread6();
        Thread s1=new Thread(s);
         s1.setName("custom thread");
          s1.start();
    }
}
