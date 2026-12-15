public class Weapon extends Item {

    int damage;

    public Weapon(String name, String description, int damage) {
        super(name, description);
        this.damage = damage;
    }

    public void showItem() {
        System.out.println(name + " - " + description);
        System.out.println("Damage: " + damage);
    }

    public int getDamage() {
        return this.damage;
    }
}
