
public class Group{

    private String name;
    private int number; //of rooms

    public Group(String name, int number){
        this.name = name;
        this.number = number;
    }

    public String getName(){
        return name;
    }

    public int getNumber(){
        return number;
    }

    int[] gRooms = new int[number]; //numbers of group rooms

    public double bill(int[] gRooms, Room[] allRooms){

        double price = 0;
        double totalPrice = 0;
 
        int a = Room.availableCount(allRooms);

        for(int i = 0; i < number; ++i){
            for(int j = 0; j < a; ++j){
                if(gRooms[j] == allRooms[i].getRoomNumber()){
                    price = allRooms[i].getPrice();
                }
            }
            totalPrice += price;
        }

        return totalPrice;
    }
}
