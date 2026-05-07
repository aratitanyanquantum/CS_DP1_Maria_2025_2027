
class FireMonster extends Monster{
    public FireMonster(String name, int health){
        super(name,health, Monster.FIRE_MONSTER_TYPE);
    }
    void ability2(Monster defender){
        System.out.println(defender.name + " heat water");
    }
    void ability3(Monster defender){}
}
