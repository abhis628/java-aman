package MultiThreading1;

public class NameChange17 extends Thread{
    public void run(){
        System.out.println("before name change " + Thread.currentThread().getName());
        try{
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("after name change " + Thread.currentThread().getName());
    }

    public static void main(String[] as){
        NameChange17 t=new NameChange17();
        t.setName("Initial");
        t.start();
        try{
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        t.setName("rename");
    }
}
