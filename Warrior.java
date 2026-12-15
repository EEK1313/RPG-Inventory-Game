public class Warrior extends Character {

    public Warrior(String name, int health, int attackPower) {
        super(name, health, attackPower);
    }

    public void useSword(Weapon weapon, Enemy enemy) {

        if (!isAlive()) {
            System.out.println(name + " cannot attack because they are defeated!");
            return;
        }

        if (!enemy.isAlive()) {
            System.out.println(enemy.name + " is already defeated!");
            return;
        }

        int damage = weapon.getDamage();

        System.out.println(name + " attacks " + enemy.name + " with a sword!");

        enemy.takeDamage(damage);
    }
}
