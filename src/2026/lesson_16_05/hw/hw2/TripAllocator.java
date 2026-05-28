
import java.util.ArrayList;

public class TripAllocator {

    private Trip[] allTrips = new Trip[16]; // trips are stored in the ascending order of the trip number
    private Student[] allStudents = new Student[250];
    private ArrayList<String> aList = new ArrayList<String>();


    public void setAllTrips(Trip [] allTrips){ this.allTrips = allTrips; }
    public void setAllStudents(Student[] allStudents){ this.allStudents = allStudents; }

    public Trip[] getAllTrips(){ return  allTrips; }
    public Student[] getAllStudents(){ return allStudents; }
    public ArrayList<String> getAList() { return aList; }

    public void assignTrip(Student s){ // 14.e assigns a trip to a student
        for(int i = 0; i < 10; ++i){
            if((allTrips[s.getPrefList(i) - 1]).getPlacesFilled() < 25){
                s.setTripAssigned(allTrips[s.getPrefList(i) - 1].getTripTitle());
                allTrips[s.getPrefList(i) - 1].updatePlacesFilled();
                allTrips[s.getPrefList(i) - 1].addStudentToTripList(s);
                return;
            }
        }
    }

    //15.c
    public void displayPlacesLeft(){ 
        for(int i = 0; i < 16; ++i){
            if(allTrips[i].getIsRunning() && allTrips[i].getPlacesFilled() < 25){
                System.out.println("Trip " + (i + 1) + ": " + allTrips[i].getTripTitle() + "             "
                    + "Places left: " + (25 - allTrips[i].getPlacesFilled()));
            }  
        }
    }

    //15.d
    public int noTrip(){
        int c = 0;
        for(int i = 0; i < 250; ++i){
            if(allStudents[i].getTripAssigned().equals("zzz")) c++;
        }
        return c;
    }

    //17.a
    public void avgPopularity(int[][] popularity, int[] tripPop){
        for(int i = 0; i < 16; ++i){
            int avg = 0;
            for(int j = 0; j < 5; ++j){
                avg += popularity[i][j];
            }
            tripPop[i] = avg / 5;
        }
    }

    //17.b 
    public void fellOf(int[][] popularity, int[] tripPop){
        for(int i = 0; i < 16; ++i){
            if(popularity[i][0] < tripPop[i]){
                System.out.println(allTrips[i].getTripTitle());
            }
        }
    }

    //18.b
    public void aMethod(int n){
        for(int i = n; i < 16; ++i){
            if(!allTrips[i].getIsRunning()){
            for(int j = 0; j < allTrips[i].getList().size(); ++j){
                aList.add((String)allTrips[i].getList().get(j));          
            }
            }
        }
    }

}
