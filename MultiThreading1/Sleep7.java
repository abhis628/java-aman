package MultiThreading1;

public class Sleep7 extends Thread{
    public void run(){
        System.out.println("step 1");
        try {
            Thread.sleep(4000);
        }catch (Exception e){
        }
         System.out.print("step 2");
    }
  public static void main(String[] as){
      Sleep7 s=new Sleep7();
      s.start();
      try{
      s.join();
     }catch(InterruptedException e){
      }
}
}