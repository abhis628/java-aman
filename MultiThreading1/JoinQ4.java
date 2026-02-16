package MultiThreading1;

public class JoinQ4 extends Thread{
    public void run(){
        System.out.println("A start");
        try{
            Thread.sleep(1000);
        }catch(Exception e){
        }
        System.out.println("A end");
    }
    public static void main(String[] as) {
          JoinQ4 s=new JoinQ4();
          s.start();
          try{
                  s.join();
          }
          catch(InterruptedException e){
          }
          System.out.println("A main after");
    }
}
