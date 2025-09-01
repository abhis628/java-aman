package Abhishek;

public class ShareResource {
    private boolean available=false;
    public synchronized void produce() throws InterruptedException{
        while(available){
            wait();
        }
        System.out.println("produced an item");
        available=true;
        notify();
    }
   public synchronized void consumer() throws InterruptedException{
        while(!available){
            wait();
        }
        System.out.println("consimed an item");
        available=false;
        notify();
   }
   public static void main(String[] as){
        ShareResource s=new ShareResource();
        Thread producer = new Thread(()->{
            try{
                for(int i=0;i<5;i++){
                    s.produce();
                }
            }catch(InterruptedException e){

            }
        });
        Thread consumer=new Thread(()->{
            try{
                for(int i=0;i<5;i++){
                    s.consumer();
                }
            }catch(InterruptedException e){

            }
        });
        producer.start();
        consumer.start();
   }
}
