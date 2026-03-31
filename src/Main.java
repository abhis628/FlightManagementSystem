//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static  void main(String[] args
    ){

      try {
          DomesticFlight flight=new DomesticFlight("AI101",2);
          Passenger p1=new Passenger(1,"aman");
          Passenger p2=new Passenger(2,"vishal");
          Passenger p3=new Passenger(3,"aman");

          flight.bookTicket(p1);
          flight.bookTicket(p2);

          flight.bookTicket(p3);
      }catch (OverbookingException e){
          System.out.println("Exception: " + e.getMessage());
      }

    }
}