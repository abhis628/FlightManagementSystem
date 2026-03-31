public interface Reservable {
    void bookTicket(Passenger passenger)throws  OverbookingException;
    void cancelTicket(Passenger passenger);
}
