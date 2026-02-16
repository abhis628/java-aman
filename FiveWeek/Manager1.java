package FiveWeek;
import java.util.Scanner;
class Manager {
    public void fullsalary(int salary,int bonus){
       salary+=bonus;
       System.out.println("full salary with bonus of manager:-" + salary);
    }
}
class Hr extends Manager {
    public void fullsalarys(int salary,int bonus){
        salary+=bonus;
        System.out.println("full salary with bonus of hr:- " + salary);
    }
}
class Employee extends Hr{
    public void fullsalarys1(int salary,int bonus){
        salary+=bonus;
        System.out.println("full salary with bonus of employee:-" + salary);
    }
  public static void main(String[] as){
      Scanner sc=new Scanner(System.in);
        Employee E=new Employee();
        System.out.print("enter salary for Manager:-");
        int salary=sc.nextInt();
        System.out.print("enter bonus for Manager:-");
        int bonus=sc.nextInt();
      System.out.print("enter salary for Manager:-");
      int salary1=sc.nextInt();
      System.out.print("enter bonus for Manager:-");
      int bonus1=sc.nextInt();
      System.out.print("enter salary for Manager:-");
      int salary2=sc.nextInt();
      System.out.print("enter bonus for Manager:-");
      int bonus2=sc.nextInt();
      E.fullsalary(salary,bonus);
      E.fullsalarys(salary1,bonus1);
      E.fullsalarys1(salary2,bonus2);
  }
}
