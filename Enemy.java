public class Enemy {

    String name;
    int health;
    int attackPower;

    public Enemy(String name, int health) {
        this.name = name;
        this.health = health;
        this.attackPower = 15;
    }

    public void takeDamage(int damage) {

        health -= damage;

        if (health < 0) {
            health = 0;
        }

        System.out.println(name + " takes " + damage + " damage!");
        System.out.println("Enemy Health: " + health);

        if (!isAlive()) {
            System.out.println(name + " has been defeated!");
        }
    }

    public void attack(Character character) {

        if (!isAlive()) {
            return;
        }

        System.out.println(name + " attacks " + character.name + "!");

        character.health -= attackPower;

        if (character.health < 0) {
            character.health = 0;
        }

        System.out.println(character.name + " takes " + attackPower + " damage!");
        System.out.println("Player Health: " + character.health);
    }

    public boolean isAlive() {
        return health > 0;
    }
}
