
# RPG Inventory Game

## Project Description

RPG Inventory Game is a simple Java-based console application developed to demonstrate Object-Oriented Programming (OOP) concepts.

The application features a warrior character, an enemy, an inventory system, weapons, health potions, and a basic turn-based combat system.

## Features

- Character creation and status display
- Enemy creation and combat
- Weapon damage system
- Health potion and healing system
- Inventory management
- Item usage and removal
- Character health and alive status checking

## Technologies Used

- Java
- Object-Oriented Programming
- ArrayList
- IntelliJ IDEA

## Project Structure

- `Main.java` – Main application entry point
- `Character.java` – Base character class
- `Warrior.java` – Player character class
- `Enemy.java` – Enemy behavior and combat
- `Item.java` – Base item class
- `Weapon.java` – Weapon implementation
- `Potion.java` – Healing potion implementation
- `Inventory.java` – Inventory management

## OOP Concepts Demonstrated

- **Inheritance:** Warrior extends Character, while Weapon and Potion extend Item.
- **Encapsulation:** Methods such as `getDamage()` provide controlled access to item data.
- **Polymorphism:** Different item types use their own implementation of `showItem()`.
- **Constructors:** Objects are initialized with constructors and `super()`.
- **Type Casting:** The inventory uses `instanceof` and type casting to identify potions.

## How to Run

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA or another Java IDE.
3. Make sure all Java files are in the same source folder.
4. Run `Main.java`.
5. View the game output in the console.

   
## Video Demonstration

A video demonstration of the RPG Inventory Game is available on YouTube.

[Watch the Project Demonstration](https://youtu.be/-_F-HgPFBqc) 


## Author

Created as a Java programming project.
