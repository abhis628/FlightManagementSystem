import java.util.ArrayList;

public class Flight implements Reservable{

    protected String flightNumber;
    protected  int capacity;
    protected ArrayList<Passenger> passengers=new ArrayList<>();

    public  Flight(String flightNumber,int capacity){
        this.flightNumber=flightNumber;
        this.capacity=capacity;
    }
    @Override
    public  void bookTicket(Passenger passenger) throws OverbookingException{

        if (passengers.size()>=capacity){
            throw  new OverbookingException("flight is full");
        }
        passengers.add(passenger);
        System.out.println(passenger.getName()+ "ticket booked");
    }
    public void cancelTicket(Passenger passenger){
        passengers.remove(passenger);
        System.out.println(passenger.getName()+"ticket canceled");
    }
    public  void  showPassengers(){
        for (Passenger p:passengers){
            System.out.println(p.getName());
            System.out.println(p.getPassengerId());
        }
    }

}
