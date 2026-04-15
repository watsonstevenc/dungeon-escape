package com.dungeon;

import java.util.ArrayList;
import java.util.HashMap;   // HashMap<K,V> = Python dict = C# Dictionary<K,V>

public class Room {

    private final String name;
    private final String description;

    // HashMap maps a Direction to a neighboring Room
    // Java generics: HashMap<Direction, Room> — both key and value types are specified
    private final HashMap<Direction, Room> exits;

    // Items on the floor of this room
    private final ArrayList<Item> items;

    // The enemy in this room (null if none)
    private Enemy enemy;

    private final boolean isExit;   // true = this room ends the game (player wins)

    public Room(String name, String description, boolean isExit) {
        this.name = name;
        this.description = description;
        this.isExit = isExit;
        this.exits = new HashMap<>();
        this.items = new ArrayList<>();
        this.enemy = null;
    }

    // Convenience constructor — most rooms are not exits
    public Room(String name, String description) {
        this(name, description, false);   // calls the other constructor — like C# : this(...)
    }

    // --- Setup methods (called when building the dungeon map) ---

    public void addExit(Direction dir, Room room) {
        exits.put(dir, room);                    // HashMap.put() = Python dict[key] = value
        room.exits.put(dir.opposite(), this);    // link back automatically
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void setEnemy(Enemy enemy) {
        this.enemy = enemy;
    }

    // --- Getters ---

    public String getName()       { return name; }
    public boolean isExit()       { return isExit; }
    public Enemy getEnemy()       { return enemy; }
    public ArrayList<Item> getItems() { return items; }

    // Look up a neighboring room by direction — returns null if no exit that way
    public Room getExit(Direction dir) {
        return exits.get(dir);               // HashMap.get() returns null if key missing
    }

    // --- Display ---

    public void describe() {
        System.out.println("\n=== " + name + " ===");
        System.out.println(description);

        // List exits
        System.out.print("Exits: ");
        if (exits.isEmpty()) {
            System.out.println("none (you're trapped!)");
        } else {
            // keySet() returns the set of keys — like Python dict.keys() or C# Dictionary.Keys
            for (Direction dir : exits.keySet()) {
                System.out.print(dir.name().toLowerCase() + " ");
            }
            System.out.println();
        }

        // List items
        if (!items.isEmpty()) {
            System.out.print("Items on the floor: ");
            for (int i = 0; i < items.size(); i++) {
                System.out.print(items.get(i).getDescription());
                if (i < items.size() - 1) System.out.print(", ");
            }
            System.out.println();
        }

        // List enemy
        if (enemy != null && enemy.isAlive()) {
            System.out.println("Enemy: " + enemy.getName()
                + " (" + enemy.getHp() + "/" + enemy.getMaxHp() + " HP) — blocks your path!");
        }
    }
}
