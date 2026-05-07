
abstract public class WaterMonster extends Monster{
    public WaterMonster(String name, int health){
        super(name,health,Monster.WATER_MONSTER_TYPE);
    }
    void ability2(Monster defender){
        output("PUT OUT FIRE");
    }
    abstract void ability3(Monster defender);
}


