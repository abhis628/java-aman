package MultiThreading1;

public class Priority11 extends Thread{
    private  String msg;
    public Priority11(String msg){
        this.msg=msg;
    }
    public void run(){
        for(int i=1;i<=30;i++) {
            System.out.println(msg + "-" + i);
        }
    }
    public static void main(String[] as){
     Priority11 s=new Priority11("low");
     s.setPriority(MIN_PRIORITY);
     s.start();
     Priority11 s1=new Priority11("high");
     s1.setPriority(MAX_PRIORITY);
     s1.start();
    }
}
