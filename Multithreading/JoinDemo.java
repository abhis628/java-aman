package Multithreading;

public class JoinDemo extends Thread{
    public void run(){
        for(int i=1;i<=3;i++){
            System.out.println(Thread.currentThread().getName() + "_" + i);
            try{
                Thread.sleep(2000);
            }catch(Exception e){

            }
        }
    }
    public static void main(String[] as) throws InterruptedException{
        JoinDemo t=new JoinDemo();
        JoinDemo t1=new JoinDemo();
        t.start();
        t.join();
       t1.start();
    }
}
