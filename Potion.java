public class Potion extends Item {

    int healing;

    public Potion(String name, String description, int healing) {
        super(name, description);
        this.healing = healing;
    }

    public void use(Character character) {
        character.heal(healing);
    }
}
