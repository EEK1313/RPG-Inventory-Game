import java.util.ArrayList;

public class Inventory {

    ArrayList<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        items.add(item);
        System.out.println(item.name + " added to inventory.");
    }

    public void showInventory() {

        System.out.println("\n--- INVENTORY ---");

        for (Item item : items) {
            item.showItem();
            System.out.println("----------------");
        }
    }

    public void usePotion(Character character) {

        for (int i = 0; i < items.size(); i++) {

            Item item = items.get(i);

            if (item instanceof Potion) {

                Potion potion = (Potion) item;

                potion.use(character);

                items.remove(i);

                System.out.println("Potion used and removed from inventory.");

                return;
            }
        }

        System.out.println("No potion available!");
    }
}
