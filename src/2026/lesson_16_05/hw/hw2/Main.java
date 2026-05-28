
public class Main {
    public static void main(String[] args) {
        TripAllocator ta = new TripAllocator();

        ta.getAllTrips()[0] = new Trip(1, "Mountain trails", "Hiking trip");
        ta.getAllTrips()[1] = new Trip(2, "City tour", "Urban exploration");
        ta.getAllTrips()[2] = new Trip(3, "Beach day", "Coastal trip");

        for (int i = 3; i < 16; i++) {
            ta.getAllTrips()[i] = new Trip(i + 1, "Trip " + (i + 1), "Description");
        }

        int[] prefs1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] prefs2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}; 
        int[] prefs3 = {2, 1, 3, 4, 5, 6, 7, 8, 9, 10}; 

        Student s1 = new Student("001", "Alice", 10, prefs1);
        Student s2 = new Student("002", "Bob", 10, prefs2);
        Student s3 = new Student("003", "Charlie", 10, prefs3);

        ta.assignTrip(s1);
        ta.assignTrip(s2);
        ta.assignTrip(s3);

        for (int i = 0; i < 8; i++) {
            int[] p = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
            ta.assignTrip(new Student("00" + (i+4), "Student" + i, 10, p));
        }

        System.out.println();
        System.out.println("--- displayPlacesLeft ---");
        ta.displayPlacesLeft();

        ta.aMethod(0);
        System.out.println(ta.getAList());
    }
}
