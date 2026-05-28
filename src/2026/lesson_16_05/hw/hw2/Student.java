public class Student {

    private String sId; // unique id of the student
    private String sName; // name of the student
    private int sGrade; // grade level of the student
    private String tripAssigned; // trip Title assigned to the student
    public int[] sPreferenceList = new int[10]; // preferred trip numbers

    public Student(String sId, String sName, int sGrade, int[]sPreferenceList) {
        this.sId = sId;
        this.sName = sName;
        this.sGrade = sGrade;
        this.sPreferenceList = sPreferenceList;
        this.tripAssigned = "zzz";
    }

    public String getId() { return sId; }
    public String getName() { return sName; }
    public int getGrade() { return sGrade; }
    public String getTripAssigned() { return tripAssigned; }
    public int getPrefList(int i) { return sPreferenceList[i]; }

    public void setTripAssigned(String tripAssigned) { this.tripAssigned = tripAssigned; }
    public void setName(String name) { this.sName = name; }
    public void setGrade(int grade) { this.sGrade = grade; }
    public void setId(String id) { this.sId = id; }
   
    // all accessor and mutator methods are present but not shown

}// end of Student class 
