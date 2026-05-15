
public class Dates{

    private int day;
    private int month;
    private int year;

    public Dates(int day, int month, int year){
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay(){
        return day;
    }

    public int getMonth(){
        return month;
    }

    public int getYear(){
        return year;
    }

    public void printDate(){
        System.out.println(day + "." + month + "." + year);
    }

    public static int stayDays(Dates x, Dates y){
        return 67;
    }

    public static Dates compareDate(Dates x, Dates y){
        if(x.getYear() * 360 + x.getMonth() * 30 + x.getDay() < y.getYear() * 360 + y.getMonth() * 30 + y.getDay()) return x;
        return y; 
    }
    
    public static Boolean equalDate(Dates x, Dates y){
        return x == y;
    }
    
}