package MultiThreading1;

public class MyThread extends Thread{
    public void run(){
        System.out.print("Hello from myThread");
    }
    public static void main(String[] as){
        MyThread t=new MyThread();
        t.start();

    }
}
