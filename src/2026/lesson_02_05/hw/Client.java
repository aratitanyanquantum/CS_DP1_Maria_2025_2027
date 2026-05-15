
public class Client{

    private int customerId;
    private String name;
    private Dates arrive;
    private Dates leave;
    private Room bedroom;

    public Client(int customerId, String name, Dates arrive, Dates leave, Room bedroom){
        setCustomerId(customerId);
        setName(name);
        setArrive(arrive);
        setLeave(leave);
        setBedroom(bedroom);
    }

    public void setCustomerId(int customerId){
        this.customerId = customerId;
    }

    public void setName(String name){
        this.name = name;
    } 
    
    public void setArrive(Dates arrive){
        this.arrive = arrive;
    } 
    
    public void setLeave(Dates leave){
        this.leave = leave;
    }

    public void setBedroom(Room bedroom){
        this.bedroom = bedroom;
    }

    public int getCustomerId(){
        return customerId;
    }

    public String getName(){
        return name;
    }
    
    public Dates getArrive(){
        return arrive;
    }
    
    public Dates getLeave(){
        return leave;
    }
    
    public Room getBedroom(){
        return bedroom;
    }

    //14 e)
    public void bill(){
        System.out.println(name);
        System.out.println(bedroom.getRoomNumber());
        arrive.printDate();
        leave.printDate();
        System.out.println(Dates.stayDays(arrive, leave));
        System.out.println(Dates.stayDays(arrive, leave) * bedroom.getPrice());
    }

}
