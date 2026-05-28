
import java.util.ArrayList;

public class Trip {

    private int tripNumber; // id of the trip
    private String tripTitle; // trip Name
    private String tripDesc; // trip description
    private int placesFilled; // number of places filled
    private boolean isRunning; // status of the trip
    private ArrayList <String> tList = new ArrayList<String>();

    public Trip(int tripNumber, String tripTitle, String tripDesc) { 
        this.tripNumber = tripNumber;
        this.tripTitle = tripTitle;
        this.tripDesc = tripDesc;
        this.placesFilled = 0;
        this.isRunning = false;
    }

    public int getTripNumber() { return tripNumber; }
    public String getTripTitle() { return tripTitle; }
    public String getTripDesc() { return tripDesc; }
    public int getPlacesFilled() { return placesFilled; }
    public boolean getIsRunning() { return isRunning; }
    public ArrayList<String> getList() { return tList; }

    public void setTripNumber(int tripNumber) { this.tripNumber = tripNumber; }
    public void setTripTitle(String tripTitle) { this.tripTitle = tripTitle; }
    public void setTripDesc(String tripDesc) { this.tripDesc = tripDesc; }
    public void setPlacesFilled(int placesFilled) { this.placesFilled = placesFilled; }
    public void setIsRunning(boolean isRunning) { this.isRunning = isRunning; }
    public void setTList(ArrayList <String> tList) { this.tList = tList; }


    public void updatePlacesFilled() {
        this.placesFilled++;
        if(placesFilled >= 10) isRunning = true;
    }

    public void addStudentToTripList(Student s){ tList.add(s.getName()); }
    // all accessor and mutator methods are present but not shown
}// end of Trip class
