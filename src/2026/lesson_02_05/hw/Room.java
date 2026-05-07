
public class Room{

    private int roomNumber;
    private int beds;
    private double price;
    private boolean empty;

    public Room(int roomNumber, int beds, double price, boolean empty){
        setRoomNumber(roomNumber);
        setBeds(beds);
        setPrice(price);
        setEmpty(empty);
    }

    public void setRoomNumber(int roomNumber){
        this.roomNumber = roomNumber;
    }

    public void setBeds(int beds){
        this.beds = beds;
    }

    public void setPrice(double pricw){
        this.price = price;
    }

    public void setEmpty(boolean empty){
        this.empty = empty;
    }

    public int getRoomNumber(){
        return roomNumber;
    }

    public int getBeds(){
        return beds;
    }

    public double getPrice(){
        return price;
    } 
    
    public boolean getEmpty(){
        return empty;
    }

    public static int availableCount(Room allRooms[]){
        int count = 0;

        for(int i = 0; i < allRooms.length; ++i){
            if(allRooms[i].empty && allRooms[i].beds == 2) count++;
        }

        return count;
    }

    //14 d)
    public static int[] findRooms(Room allRooms[]){

        int[] a = new int[availableCount(allRooms)];
        int j = 0;

        for(int i = 0; i < allRooms.length; ++i){
            if(allRooms[i].empty && allRooms[i].beds == 2){
                a[j] = allRooms[i].roomNumber;
                j++;
            }
        }

        return a;
    }

}
