package com.dungeon;

// Scanner reads from standard input — like Python's input() or C#'s Console.ReadLine()
import java.util.Scanner;

public class Game {

    private Player player;
    private Room currentRoom;

    // Scanner is declared as a field so we don't create/destroy it on every input read
    private final Scanner scanner = new Scanner(System.in);

    // --- Build the dungeon ---
    // This method wires up all rooms, items, and enemies.
    // Java Map Layout:
    //
    //  [Entrance] --EAST--> [Guard Room] --EAST--> [Armory]
    //                                                  |
    //                                               SOUTH
    //                                                  |
    //                                          [Potion Room] --EAST--> [Escape Tunnel (EXIT)]

    private void buildDungeon() {
        // Create rooms
        Room entrance   = new Room("Dungeon Entrance",
            "A cold, damp stone room. Torchlight flickers on the walls. You hear dripping water.");
        Room guardRoom  = new Room("Guard Room",
            "A cluttered barracks. Broken chains hang from the ceiling. Something moves in the shadows.");
        Room armory     = new Room("Armory",
            "Weapon racks line the walls. Most are empty, but one holds a rusty sword.");
        Room potionRoom = new Room("Alchemist's Storeroom",
            "Shelves of bottles and vials. Most are shattered, but a glowing flask catches your eye.");
        Room exitRoom   = new Room("Escape Tunnel", "A narrow tunnel leads upward toward daylight!", true);

        // Connect rooms (addExit links both directions automatically)
        entrance.addExit(Direction.EAST, guardRoom);
        guardRoom.addExit(Direction.EAST, armory);
        armory.addExit(Direction.SOUTH, potionRoom);
        potionRoom.addExit(Direction.EAST, exitRoom);

        // Add items to rooms
        armory.addItem(new Weapon("Rusty Sword", 15));
        potionRoom.addItem(new Potion("Glowing Flask", 40));

        // Add enemies
        guardRoom.setEnemy(new Enemy("Dungeon Guard", 50, 12));

        currentRoom = entrance;
    }

    // --- Entry point for the game ---

    public void start() {
        System.out.println("========================================");
        System.out.println("       DUNGEON ESCAPE — a Java game     ");
        System.out.println("========================================");
        System.out.print("Enter your name, adventurer: ");

        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = "Hero";

        player = new Player(name);

        buildDungeon();

        System.out.println("\nWelcome, " + player.getName() + "!");
        System.out.println("You are trapped in a dungeon. Find the exit before it's too late.");
        System.out.println("Commands: go <dir>, look, pick up <item>, use <item>, fight, status, help");

        currentRoom.describe();
        gameLoop();
    }

    // --- Main game loop ---
    // This runs until the player wins, dies, or quits.
    // The pattern: read input → parse → execute → repeat

    private void gameLoop() {
        while (player.isAlive()) {
            System.out.print("\n> ");
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.isEmpty()) continue;

            // Parse the command — Java has no match/switch on strings before Java 14 (as expressions)
            // We use if/else chains here for clarity
            if (input.equals("help")) {
                printHelp();
            } else if (input.equals("look")) {
                currentRoom.describe();
            } else if (input.equals("status")) {
                player.printStatus();
            } else if (input.startsWith("go ")) {
                handleGo(input.substring(3).trim());
            } else if (input.startsWith("pick up ")) {
                handlePickUp(input.substring(8).trim());
            } else if (input.startsWith("use ")) {
                handleUse(input.substring(4).trim());
            } else if (input.equals("fight") || input.equals("attack")) {
                handleFight();
            } else if (input.equals("quit") || input.equals("exit")) {
                System.out.println("You retreat into the shadows. Goodbye, " + player.getName() + ".");
                return;
            } else {
                System.out.println("Unknown command. Type 'help' for a list of commands.");
            }

            // Check for death after every action
            if (!player.isAlive()) {
                System.out.println("\n*** You have been defeated! Game over. ***");
                return;
            }
        }
    }

    // --- Command handlers ---

    private void handleGo(String dirInput) {
        Direction dir = Direction.fromString(dirInput);

        if (dir == null) {
            System.out.println("Go where? Try: go north, go east, go south, go west");
            return;
        }

        // Check if there's a living enemy blocking the way
        Enemy enemy = currentRoom.getEnemy();
        if (enemy != null && enemy.isAlive()) {
            System.out.println("The " + enemy.getName() + " blocks your path! You must fight first.");
            return;
        }

        Room next = currentRoom.getExit(dir);
        if (next == null) {
            System.out.println("There's no exit to the " + dir.name().toLowerCase() + ".");
            return;
        }

        currentRoom = next;
        currentRoom.describe();

        // Check win condition
        if (currentRoom.isExit()) {
            System.out.println("\n*** You found the exit! You escaped the dungeon! ***");
            System.out.println("Congratulations, " + player.getName() + "! You win!");
            System.exit(0);   // Java's way to exit the process, like sys.exit() in Python
        }
    }

    private void handlePickUp(String itemName) {
        // Iterate over items in the room and pick up the matching one
        for (Item item : currentRoom.getItems()) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                player.pickUp(item);
                currentRoom.getItems().remove(item);   // remove from room
                return;
            }
        }
        System.out.println("There's no '" + itemName + "' here.");
    }

    private void handleUse(String itemName) {
        boolean used = player.useItem(itemName);
        if (!used) {
            System.out.println("You don't have a '" + itemName + "' in your inventory.");
        }
    }

    private void handleFight() {
        Enemy enemy = currentRoom.getEnemy();

        if (enemy == null || !enemy.isAlive()) {
            System.out.println("There's nothing to fight here.");
            return;
        }

        System.out.println("\n--- Combat: " + player.getName() + " vs " + enemy.getName() + " ---");

        // Simple turn-based combat: player always attacks first
        while (player.isAlive() && enemy.isAlive()) {
            // Player's turn
            int playerDamage = player.attackEnemy(enemy);
            System.out.println("You hit the " + enemy.getName() + " for " + playerDamage + " damage!");
            enemy.printStatus();

            if (!enemy.isAlive()) {
                System.out.println("The " + enemy.getName() + " is defeated!");
                break;
            }

            // Enemy's turn
            int enemyDamage = enemy.attack(player);
            System.out.println("The " + enemy.getName() + " hits you for " + enemyDamage + " damage!");
            System.out.println("Your HP: " + player.getHp() + "/" + player.getMaxHp());
        }
    }

    private void printHelp() {
        System.out.println("Commands:");
        System.out.println("  go <direction>    — move (north/south/east/west, or n/s/e/w)");
        System.out.println("  look              — describe the current room");
        System.out.println("  pick up <item>    — pick up an item from the floor");
        System.out.println("  use <item>        — use an item from your inventory");
        System.out.println("  fight             — attack the enemy in this room");
        System.out.println("  status            — show your HP and inventory");
        System.out.println("  quit              — give up and exit");
    }
}
