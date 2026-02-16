package MultiThreading1;

public class Join8 extends Thread{
    public void run(){
        System.out.println("A start");
        try{
            Thread.sleep(500);
        }catch(Exception e){

        }
        System.out.println("A end");
    }
    public static void main(String[] as){
     Join8 s=new Join8();
     s.start();
     try{
         s.join();
     }catch(InterruptedException e){

     }
     System.out.println("main after A");
    }
}
