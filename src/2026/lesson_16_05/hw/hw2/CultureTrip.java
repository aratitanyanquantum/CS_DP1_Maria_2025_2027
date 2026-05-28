
public class CultureTrip extends Trip {

    private boolean hasCam;

    public CultureTrip(int tripNumber, String tripTitle, String tripDesc, 
                        boolean hasCam) {
        super(tripNumber, tripTitle, tripDesc); 
        setHasCam(hasCam);
    }

    public void setHasCam(boolean hasCam) { this.hasCam = hasCam; }

    public boolean getHasCam(){ return hasCam; }

}
