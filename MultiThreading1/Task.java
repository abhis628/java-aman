package MultiThreading1;

import java.util.Scanner;

public class Task implements Runnable{
    int t;
    public Task(int t){
        this.t=t;
    }
    public void run(){
        for(int i=1;i<=5;i++){
            try{
                Thread.sleep(t);
            }catch(Exception e){

            }
            System.out.println(i);
        }
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter time in milli second:-");
        int t=sc.nextInt();
        Task T=new Task(t);
        T.run();

    }
}
