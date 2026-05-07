
public class Splashy extends WaterMonster{

    public Splashy(String name, int health) {
        super(name, health);
    }

    @Override
    void ability3(Monster defender) {
        System.out.println("DOING CLEANING");
    }
}
