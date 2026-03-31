public class DomesticFlight  extends Flight{
    public DomesticFlight(String fligthNumber,int capacity){
        super(fligthNumber,capacity);
    }
    public void flightTyp(){
        System.out.println("Domestic Flight");
    }

}
