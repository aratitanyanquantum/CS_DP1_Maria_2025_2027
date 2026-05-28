public class Arena {
    public Monster[] monsters = new Monster[10];
    int monsterCount = 0;

    public void addMonster(Monster m) {
        if (monsterCount == 10) {
            System.out.println("Place is full");
        } else {
            boolean found = false;
            for (int i = 0; i < monsterCount; i++) {
                if (monsters[i] == m) {
                    found = true;
                }
            }
            if (!found) {
                monsters[monsterCount] = m;
                monsterCount++;
            }
        }
    }

    public void removeMonster(Monster m) {
        for (int i = 0; i < monsterCount; i++) {
            if (monsters[i] == m) {
                for (int j = i + 1; j < monsterCount; j++) {
                    monsters[j - 1] = monsters[j];
                }
                monsterCount--;
                break;
            }
        }
    }

    public void doOneOnOneBattle(Monster A, Monster B) {
        while (A.health > 0 && B.health > 0) {
            A.attack(B);
            System.out.println(A.name + " attacked " + B.name);
            B.attack(A);
            System.out.println(B.name + " attacked " + A.name);
        }
        if (A.health > B.health) {
            Monster.output(A.name + " WINS!");
        } else if (B.health > A.health) {
            Monster.output(B.name + " WINS!");
        } else {
            Monster.output("IT IS A DRAW!");
        }
    }
}