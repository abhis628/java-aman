package MultiThreading1;

public class IsAlive10 extends Thread{
    public void run(){
        try{
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
    public static void main(String[] as){
        IsAlive10 s=new IsAlive10();
        s.start();
        System.out.println(s.isAlive());
        IsAlive10 s1=new IsAlive10();
        System.out.println(s1.isAlive());
    }
}
