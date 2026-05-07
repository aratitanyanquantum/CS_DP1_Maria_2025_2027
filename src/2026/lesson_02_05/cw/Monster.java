
abstract public class Monster{

    public static final int ICE_MONSTER_TYPE = 1;
    public static final int WATER_MONSTER_TYPE = 2;
    public static final int FIRE_MONSTER_TYPE = 3;

    public String name = "Unknown";
    public int health = 100;
    public int strength = 10;
    public int monsterType = 0;

    public Monster(String name, int health, int monsterType){
        this.name = name;
        this.health = health;
        this.monsterType = monsterType;
    }

    private static int rollDice(){
        return new java.util.Random().nextInt(12) + 1;
    }

    public static void output(String message){
        System.out.println(message);
    }

    public void attack(Monster defender){

        int damage = rollDice();
        defender.health -= damage;

        if(defender.health > 0){
            output(defender.name);
            output(damage + " ");
            output(defender.health + "");
        }
        else{
            defender.health = 0;
            output(defender.name + " must leave game");
        }

    }

    void ability1_Heal(Monster defender){
        defender.health += 10;
    }

    abstract void ability2(Monster defender);

    abstract void ability3(Monster defender);
}
