package MultiThreading1;

public class MultipleThread14 extends Thread{
    public void run(){
        System.out.println("Hello from Thread " + Thread.currentThread().getName());
    }
    public static void main(String[] as){
     MultipleThread14 s=new MultipleThread14();
     MultipleThread14 s1=new MultipleThread14();
     MultipleThread14 s2=new MultipleThread14();
     s.setName("Worker-1");
     s1.setName("Worker-2");
     s2.setName("Worker-3");

     s.start();
     s1.start();
     s2.start();
    }
}
