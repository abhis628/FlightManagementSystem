public class InternationalFlight extends Flight {
    public InternationalFlight(String flightNumber,int capacity){
        super(flightNumber,capacity);
    }
    public  void flightType(){
        System.out.println("International Flight");
    }
}
