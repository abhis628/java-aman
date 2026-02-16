package MultiThreading1;

public class CompareThread18 extends Thread{
    public CompareThread18(String name){
        super(name);
    }
    public void run(){
        System.out.println("Running:- " + getName());
    }
    public static void main(String[] as){
        CompareThread18 A=new CompareThread18("Thread-A");
        CompareThread18 B=new CompareThread18("Thread-B");
        A.setPriority(Thread.NORM_PRIORITY);

        B.setPriority(Thread.MAX_PRIORITY);
        System.out.println(A.getName() + "priority " + A.getPriority());
        System.out.println(B.getName() + "priority " + B.getPriority());

        if(B.getPriority()>A.getPriority()){
            System.out.println(B.getName() + "is higher then " + A.getName());
        }else if(A.getPriority()>B.getPriority()){
            System.out.println(A.getName() + "is higher then " + B.getName());
        }else{
            System.out.println("both thread is equal priority");
        }
        A.start();
        B.start();
    }
}
