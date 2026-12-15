public class Character {

    String name;
    int health;
    int attackPower;

    public Character(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
    }

    public void showStats() {
        System.out.println("Name: " + name);
        System.out.println("Health: " + health);
        System.out.println("Attack Power: " + attackPower);
    }

    public void heal(int amount) {

        if (amount <= 0) {
            System.out.println("Invalid healing amount!");
            return;
        }

        health += amount;

        if (health > 100) {
            health = 100;
        }

        System.out.println(name + " healed by " + amount + " HP!");
        System.out.println("Current Health: " + health);
    }

    public boolean isAlive() {
        return health > 0;
    }
}
