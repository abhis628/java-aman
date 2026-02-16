package MultiThreading1;

public class SimpleThread5 extends Thread implements Runnable{
    public void run(){
        System.out.println("Thread " + getName() + " is running");
    }

    public static void main(String[] as){
        SimpleThread5 s=new SimpleThread5();
        SimpleThread5 s1=new SimpleThread5();
        s.setName("worker-1");
        s.start();
    }
}
