package MultiThreading1;

public class SleepYeld15 extends Thread{
    public void run(){
        for(int i=1;i<=4;i++){
            System.out.println("Iteration " + i + "by " + Thread.currentThread().getName());
            Thread.yield();
            try{
                Thread.sleep(200);
            }catch(InterruptedException e){

            }
        }
    }

    public static void main(String[] as){
        SleepYeld15 s=new SleepYeld15();
        SleepYeld15 s1=new SleepYeld15();
        s.setName("Worker-A");
        s1.setName("Worker-B");
        s.start();
        s1.start();
    }
}
