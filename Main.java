public class Main {

    public static void main(String[] args) {

        System.out.println("==========================");
        System.out.println("    RPG INVENTORY GAME");
        System.out.println("==========================");

        // Create player
        Warrior player = new Warrior("Dorian", 100, 25);

        System.out.println("\n--- CHARACTER ---");
        player.showStats();

        // Create enemy
        Enemy enemy = new Enemy("Scara", 100);

        System.out.println("\n--- ENEMY ---");
        System.out.println("Enemy: " + enemy.name);
        System.out.println("Health: " + enemy.health);

        // Create inventory
        Inventory inventory = new Inventory();

        // Create items
        Weapon sword = new Weapon(
                "Iron Sword",
                "A basic iron sword",
                30
        );

        Potion potion = new Potion(
                "Health Potion",
                "Restores health",
                50
        );

        // Add items
        inventory.addItem(sword);
        inventory.addItem(potion);

        // Display inventory
        inventory.showInventory();

        // Use potion
        System.out.println("\n--- USING POTION ---");

        player.health = 50;
        inventory.usePotion(player);

        // Try using potion again
        System.out.println("\n--- TRYING POTION AGAIN ---");
        inventory.usePotion(player);

        // Combat
        System.out.println("\n--- COMBAT ---");

        while (player.isAlive() && enemy.isAlive()) {

            player.useSword(sword, enemy);

            if (!enemy.isAlive()) {
                break;
            }

            enemy.attack(player);
        }

        // Battle result
        System.out.println("\n--- BATTLE RESULT ---");

        if (player.isAlive()) {
            System.out.println("Dorian defeated Scara!");
        } else {
            System.out.println("Dorian has been defeated!");
        }

        // Final status
        System.out.println("\n--- FINAL STATUS ---");

        player.showStats();

        System.out.println(enemy.name + " Health: " + enemy.health);

    }
}
