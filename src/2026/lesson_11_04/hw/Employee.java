
class Employee{

    private String name;
    private String lastName;
    private int age;
    private double weight;
    private long salary;
    private String country;
    private boolean gender;
    private String gmail;

    public Employee(String name,String lastName, int age, double weight, long salary, 
    String country, boolean gender, String gmail){
        setName(name);
        setLastName(lastName);
        setAge(age);
        setWeight(weight);
        setSalary(salary);
        setCountry(country);
        setGender(gender);
        setGmail(gmail);
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public String getLastName(){
        return lastName;
    }

    public void setAge(int age){
        if(age < 0 || age > 150) age = 67;
        this.age = age;
    }

    public int getAge(){
        return age;
    }

    public void setWeight(double weight){
        this.weight = weight;
    }

    public double getWeight(){
        return weight;
    }

    public void setSalary(long salary){
        this.salary = salary;
    }

    public long getSalary(){
        return salary;
    }

    public void setCountry(String country){
        this.country = country;
    }

    public String getCountry(){
        return country;
    }

    public void setGender(boolean gender){
        this.gender = gender;
    }

    public boolean getGender(){
        return gender;
    }

    public void setGmail(String gmail){
        this.gmail = gmail;
    }

    public String getGmail(){
        return gmail;
    }

    public void printAllInfo(){
        System.out.println(name);
        System.out.println(lastName);
        System.out.println(age);
        System.out.println(weight);
        System.out.println(salary);
        System.out.println(country);
        System.out.println(gender);
        if(isValid()) System.out.println(gmail);
    }

    public void printSmInfo(){
        System.out.println(name + " " + lastName + country);
    }
    
    public boolean isValid(){
        return ex10.isValid(gmail);
    }

    public static void main(String[] args) {

        Sportsman s1 = new Sportsman("Fermin", "Lopez", 21, 67, 676767, "Spain", false, "ferminLopez67@gmail.com", "Barca", 1);
        Sportsman s2 = new Sportsman("Michael", "Olise", 24, 67, 67676767, "France", false, "nonchalantking@gmail.com", "Bayern", 1);
        Sportsman s3 = new Sportsman("Kylian", "Mbappe", 27, 67, 676767676, "France", false, "dictator@gmail.com", "Real Madrid", 23);

        s1.printInfo();
        System.out.println("");
        s2.printInfo();
        System.out.println("");
        s3.printInfo();
 
    }

}

class Sportsman extends Employee{

    private String team;
    private int titles;

    void setTeam(String team){
        this.team = team;
    }

    String getTeam(){
        return team;
    }

    void setTitles(int titles){
        this.titles = titles;
    }

    int getTitles(){
        return this.titles;
    }

    public Sportsman(String name, String lastName, int age, double weight, long salary,
    String country, boolean gender, String gmail, String team, int titles){

        super(name, lastName, age, weight, salary, country, gender, gmail);
        setTeam(team);
        setTitles(titles);

    }

    public void printInfo(){

        System.out.println("---------------------");
        printAllInfo();
        System.out.println(team);
        System.out.println(titles);
        System.out.println("---------------------");

    }

}
