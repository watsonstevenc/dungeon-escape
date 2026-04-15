package com.dungeon;

// ArrayList is Java's dynamic array — like Python's list or C#'s List<T>
// You must import it explicitly (no automatic imports in Java)
import java.util.ArrayList;
import java.util.Random;

public class Player {

    private final String name;
    private int hp;
    private final int maxHp;
    private int baseAttack;
    private Weapon equippedWeapon;   // null if no weapon equipped (Java uses null, not None or nullptr)

    // ArrayList<Item> — generics work like C# List<T>, unlike Python which is just a plain list
    // The type parameter <Item> means this list can only hold Item objects
    private final ArrayList<Item> inventory;

    private static final Random random = new Random();

    public Player(String name) {
        this.name = name;
        this.hp = 100;
        this.maxHp = 100;
        this.baseAttack = 10;
        this.equippedWeapon = null;
        this.inventory = new ArrayList<>();   // new ArrayList<>() — diamond operator infers the type
    }

    // --- Getters (no C#-style properties — just plain methods) ---

    public String getName()  { return name; }
    public int getHp()       { return hp; }
    public int getMaxHp()    { return maxHp; }
    public boolean isAlive() { return hp > 0; }

    public int getAttackPower() {
        int bonus = (equippedWeapon != null) ? equippedWeapon.getAttackBonus() : 0;
        return baseAttack + bonus;
    }

    // --- Actions ---

    public void takeDamage(int amount) {
        hp -= amount;
        if (hp < 0) hp = 0;
    }

    public void heal(int amount) {
        hp += amount;
        if (hp > maxHp) hp = maxHp;   // cap at max
    }

    public void equipWeapon(Weapon w) {
        this.equippedWeapon = w;
    }

    public void pickUp(Item item) {
        inventory.add(item);
        System.out.println("Picked up: " + item.getName());
    }

    // Try to use an item by name — returns true if found and used
    public boolean useItem(String itemName) {
        // Enhanced for-loop (for-each) — same as C# foreach, Python for-in
        for (Item item : inventory) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                item.use(this);
                // Remove consumables (potions) after use, keep weapons
                if (!(item instanceof Weapon)) {
                    inventory.remove(item);
                }
                return true;
            }
        }
        return false;
    }

    // Attack an enemy — returns damage dealt
    public int attackEnemy(Enemy enemy) {
        int damage = getAttackPower() / 2 + random.nextInt(getAttackPower()) + 1;
        enemy.takeDamage(damage);
        return damage;
    }

    public void printStatus() {
        System.out.println("=== " + name + " ===");
        System.out.println("HP: " + hp + "/" + maxHp);
        System.out.println("Attack: " + getAttackPower()
            + (equippedWeapon != null ? " (weapon: " + equippedWeapon.getName() + ")" : ""));
        System.out.print("Inventory: ");
        if (inventory.isEmpty()) {
            System.out.println("(empty)");
        } else {
            // String.join with a lambda/stream would be more idiomatic in modern Java,
            // but a simple loop is clearer for learning
            for (int i = 0; i < inventory.size(); i++) {
                System.out.print(inventory.get(i).getDescription());
                if (i < inventory.size() - 1) System.out.print(", ");
            }
            System.out.println();
        }
    }
}
