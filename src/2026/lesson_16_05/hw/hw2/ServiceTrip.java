
public class ServiceTrip extends Trip {

    private boolean commSkills;

    public ServiceTrip(int tripNumber, String tripTitle, String tripDesc, 
                        boolean hasCam) {
        super(tripNumber, tripTitle, tripDesc); 
        setCommSkills(commSkills);
    }

    public void setCommSkills(boolean commSkills) { this.commSkills = commSkills; }

    public boolean getCommSkills(){ return commSkills; }

}
