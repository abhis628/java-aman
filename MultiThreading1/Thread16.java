package MultiThreading1;

public class Thread16 extends Thread{
    public void run(){
        try{
            Thread.sleep(800);
        }catch(InterruptedException e){

        }
    }
    public static void main(String[] as){
     Thread16 t=new Thread16();
     t.start();
     while (t.isAlive()){
         System.out.println("thread is alive");
         try{
             Thread.sleep(300);
         } catch (InterruptedException e) {
             throw new RuntimeException(e);
         }
     }
     try{
         t.join();
     } catch (InterruptedException e) {
         throw new RuntimeException(e);
     }
     System.out.println("thread is not alive");
     System.out.println("program is ends");
    }
}
