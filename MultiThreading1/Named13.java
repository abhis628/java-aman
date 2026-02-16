package MultiThreading1;

public class Named13 extends Thread{
    String name;
    public Named13(String name){
        super(name);
    }
    public void run(){
        for(int i=1;i<=3;i++){
            System.out.println("cheking..");
            try{
                Thread.sleep(2000);
            }catch(InterruptedException e){

            }
        }
    }
    public static void main(String[] as){
     Named13 s=new Named13("Checker");
     s.setPriority(Thread.NORM_PRIORITY);
     s.start();
     System.out.println("Thread name " + s.getName());
     System.out.println("Thread priority " + s.getPriority());
     System.out.println(" is alive " + s.isAlive());

     try{
         s.join();
     }catch(InterruptedException e){

     }
     System.out.println("is Alive after join " + s.isAlive());
    }
}
