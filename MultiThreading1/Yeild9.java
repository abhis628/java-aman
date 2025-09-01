package MultiThreading1;

public class Yeild9 extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println(Thread.currentThread().getName() + "-" + i);
            Thread.yield();
        }
    }
    public static void main(String[] as){
        Yeild9 s=new Yeild9();
        Yeild9 s1=new Yeild9();
        s.start();
        s1.start();
    }
}
