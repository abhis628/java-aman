package MultiThreading1;

public class Deamon12 extends Thread{
    public void run(){
        if(Thread.currentThread().isDaemon()){

            System.out.println("Deamon working");
            try{
            Thread.sleep(3000);

            }catch(InterruptedException e){

            }
        }else{
            System.out.println("User worker");
        }
    }
    public static void main(String[] as){
     Deamon12 s=new Deamon12();
     Deamon12 s1=new Deamon12();
     s.setDaemon(true);
     s.start();
     try{
         Thread.sleep(3000);
     }catch(InterruptedException e){

     }
    }
}
