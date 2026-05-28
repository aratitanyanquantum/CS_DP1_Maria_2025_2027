
public class AdventureTrip extends Trip {

    private boolean isPhysicallyFit;
    private boolean hasTrekkingShoes;

    public AdventureTrip(int tripNumber, String tripTitle, String tripDesc, 
                         boolean isPhysicallyFit, boolean hasTrekkingShoes) {
        super(tripNumber, tripTitle, tripDesc); 
        setIsPhysicallyFit(isPhysicallyFit);
        setHasTrekkingShoues(hasTrekkingShoes);
    }

    public void setIsPhysicallyFit(boolean isPhysicallyFit){ this.isPhysicallyFit = isPhysicallyFit; }
    public void setHasTrekkingShoues(boolean hasTrekkingShoes) { this.hasTrekkingShoes = hasTrekkingShoes; }

    public boolean getIsPhysicallyFit(){ return isPhysicallyFit; }
    public boolean getHasTrekkingShoes(){ return hasTrekkingShoes; }

}
