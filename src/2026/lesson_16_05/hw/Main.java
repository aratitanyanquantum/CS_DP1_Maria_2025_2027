
public class Main{

    public static void main(String[] args) {
        
        POSline l1 = new POSline();
        POSline l2 = new POSline();

        l1.joinLine(new Cart("A"));
        l1.joinLine(new Cart("B"));
        l1.joinLine(new Cart("C"));
        l1.joinLine(new Cart("D"));
        l1.joinLine(new Cart("E"));

        l2 = POSsystem.split(l1);

        for (int i = 0; i < 5; i++) {
            System.out.println(l1.getLine(i));
        }
    }
}