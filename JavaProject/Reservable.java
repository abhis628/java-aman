package JavaProject;

import java.util.Scanner;

public interface Reservable {
   void Book(Passenger passenger)throws OverbookingException;
   void cancel(Passenger passenger)throws FlightNotFoundException;
}
class OverbookingException extends Exception{
    public OverbookingException(String msg){
        super(msg);
    }
}
class FlightNotFoundException extends Exception{
    public FlightNotFoundException(String msg){
        super(msg);
    }
}
 abstract class Flight implements Reservable{
     String Flightname;
     String Flightnumber;
     String source;
     String destination;
     int capacity;
     int bookseat;
    public Flight(String Flightname,String Flightnumber,String source,String destination,int capacity){
        this.Flightname=Flightname;
        this.Flightnumber=Flightnumber;
        this.source=source;
        this.destination=destination;
        this.capacity=capacity;
        this.bookseat=0;
    }
    public void Book(Passenger passenger)throws OverbookingException{
        if(bookseat>=capacity){
            throw new OverbookingException("Flight:- " + Flightnumber + " fully booked");
        }else{
            bookseat++;
            System.out.println("ticket booked for:-" + passenger.name +  " on Flight " + Flightnumber);
        }
    }
    public void cancel(Passenger passenger)throws FlightNotFoundException{
        if(bookseat<=0){
            throw new FlightNotFoundException("No booking found for " + Flightnumber);
        }else {
            bookseat--;
            System.out.println("ticket cancle for " + passenger.name + " on flight " + Flightnumber);
        }
    }
}
class DomesticFlight extends Flight{
    public DomesticFlight(String Flightname,String Flightnumber,String destination,String source,int capacity){
        super(Flightname,Flightnumber,destination,source,capacity);
    }
}
class InternationalFlight extends Flight{
    public InternationalFlight(String Flightname,String Flightnumber,String destination,String source,int capacity){
        super(Flightname,Flightnumber,destination,source,capacity);
    }
}
class Passenger{
    int passengerId;
    String name;
    int age;
    String passportnumber;
  public Passenger(int passengerId,String name,int age,String passportnumber){
      this.passengerId=passengerId;
      this.name=name;
      this.age=age;
      this.passportnumber=passportnumber;
  }
}
class Ticket{
    int ticketId;
    Flight flight;
    Passenger passenger;
    String status;
    public Ticket(int ticketId,Flight flight,Passenger passenger){
      this.ticketId=ticketId;
      this.flight=flight;
      this.passenger=passenger;
      this.status="Booked";
  }
 public void generateETicket(){
     System.out.println("\n---E-Ticket---");
     System.out.println("TicketId: " + ticketId);
     System.out.println("Passenger: " + passenger.name);
     System.out.println("Flight: " + flight.Flightnumber + "[ " + flight.destination + "]");
     System.out.println("Status: " + status);
     System.out.println("----------\n");
 }
}
class Booking{
   public void BookTicket(Flight flight,Passenger passenger,int ticketId){
       try{
           flight.Book(passenger);
           Ticket ticket=new Ticket(ticketId,flight,passenger);
           ticket.generateETicket();
       }catch(OverbookingException e){
           System.out.println(e.getMessage());
       }
   }
   public void cancleTicket(Flight flight,Passenger passenger){
       try{
           flight.cancel(passenger);
           System.out.println("Booking cancelled successfully");
       }catch(FlightNotFoundException e){
           System.out.println(e.getMessage());
       }
   }
}

class FlightReservationSystem{
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        Booking booking=new Booking();
//       System.out.print("enter flight name:-");
//       String flightname=sc.nextLine();
//       System.out.print("enter flight number:-");
//       String flightnumber=sc.nextLine();
//       System.out.print("enter source:-");
//       String source=sc.nextLine();
//       System.out.print("enter destination:-");
//       String destination=sc.nextLine();
//       System.out.print("enter capacity:-");
//       int capacity=sc.nextInt();
       Flight flight=new DomesticFlight("Ai101","am1234","patne","delhi",2);
       Flight flight1=new InternationalFlight("swd","w345","ptna","mumbai",5);
       int ticketcounter=100;
       int choice;
       do{
       System.out.println("----flight resevation system----");
       System.out.println("1.BOOK flight");
       System.out.println("2.Cancel flight");
       System.out.println("3.Exit");
       System.out.print("enter choice:-");
        choice=sc.nextInt();

           switch(choice){
               case 1:
                   System.out.print("enter passenger Id:-");
                   int passengerId=sc.nextInt();
                   sc.nextLine();
                   System.out.print("enter name:-");
                   String name=sc.nextLine();
                   System.out.print("enter Age:-");
                   int age=sc.nextInt();
                   sc.nextLine();
                   System.out.print("enter passport number:-");
                   String passportnumber=sc.nextLine();
                 Passenger p=new Passenger(passengerId,name,age,passportnumber);
                   booking.BookTicket(flight,p,ticketcounter++);
                   break;

               case 2:
                   System.out.print("enter passenger name to cancel:-");
                   sc.nextLine();
                   String pname=sc.nextLine();
                   Passenger dummy=new Passenger(0,pname,0,null);
                   booking.cancleTicket(flight,dummy);
                   break;

               case 3:
                   System.out.print("Exiting");
                   break;
               default:
                   System.out.print("invailid choice please select between 1 to 3");
           }
       }while(choice!=3);
    }
}