package MultiThreading1;

public class Demon19 extends Thread{
    public Demon19(String name, boolean daemon){
        super(name);
        setDaemon(daemon);

    }
    public void run(){
        for(int i=1;i<=3;i++){
            Thread t2=new Thread();
            System.out.println("I am " + t2.getName() + ", deamon " + t2.isDaemon());
            try{
                Thread.sleep(300);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    public static void main(String[] as){
        Demon19 t=new Demon19("Deamon worker",true);
        Demon19 t1=new Demon19("normal worker",false);
        t.start();
        t1.start();
    }
}
