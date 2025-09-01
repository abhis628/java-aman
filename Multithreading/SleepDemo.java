package Multithreading;

public class SleepDemo extends Thread {
    public void run(){

        for(int i=1;i<=5;i++){
             try{
                 Thread.sleep(5000);
             }catch(Exception e){

             }
             System.out.println(i + " " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] as){
       SleepDemo t=new SleepDemo();
       t.start();
    }
}
