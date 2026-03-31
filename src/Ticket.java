public class Ticket {
    private int ticketId;
    private Passenger passenger;
    private String flightNumber;

    public  Ticket(int ticketId,Passenger passenger ,String flightNumber){
        this.ticketId=ticketId;
        this.passenger=passenger;
        this.flightNumber=flightNumber;
    }

    public  void generateETicket(){
        System.out.println("E-Ticket Generated");
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Passenger: " + passenger.getName());
        System.out.println("Flight: " + flightNumber);
    }
}
