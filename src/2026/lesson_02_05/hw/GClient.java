
public class GClient extends Client{

    private String gName; 

    public GClient(int customerId, String name, Dates arrive, Dates leave, Room bedroom, String gName){
        super(customerId, name, arrive, leave, bedroom);
        this.gName = gName;
    }
    
}
