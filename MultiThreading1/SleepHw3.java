package MultiThreading1;

import java.util.Scanner;

public class SleepHw3 extends Thread{
    int t;
    public SleepHw3(int t){
        this.t=t;
    }
    public void run(){
        for(int i=1;i<=5;i++){
            try{
                Thread.sleep(t);
            }catch(Exception e){

            }
            System.out.println("working..");
        }
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter time in milli second:-");
        int t=sc.nextInt();
        SleepHw3 T=new SleepHw3(t);
        T.start();
    }
}
