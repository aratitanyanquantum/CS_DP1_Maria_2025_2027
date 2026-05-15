
public class Flamey extends FireMonster{

    public Flamey(String name, int health) {
        super(name, health);
    }

    @Override
    void ability3(Monster defender) {
        System.out.println("DOING BURNING");
    }
}
