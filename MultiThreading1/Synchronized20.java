package MultiThreading1;
class Counter {
    private int count=0;
    public synchronized void increment(){
        count++;
    }
    public int getCount(){
        return count++;
    }
}
public class Synchronized20 extends Thread{
    private Counter counter;
    public Synchronized20(Counter counter){
        this.counter=counter;
    }
    public void run(){
        for(int i=0;i<1000;i++){
            counter.increment();
        }
    }
    public static void main(String[] as){
        Counter counter=new Counter();
        Synchronized20 t=new Synchronized20(counter);
        Synchronized20 t1=new Synchronized20(counter);
        Synchronized20 t2=new Synchronized20(counter);
        t.start();
        t1.start();
        t2.start();
        try{
            t.join();
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("final count " + counter.getCount());
    }
}
