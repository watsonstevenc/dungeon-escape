package com.dungeon;

// Weapon implements the Item interface — it must provide getName() and use().
// "implements" in Java = ":" for interfaces in C# = not really a thing in Python (just duck typing)
public class Weapon implements Item {

    // Fields are private by default convention — access via getters/setters
    // Java has NO C#-style properties (get; set;) — you write methods manually
    private final String name;   // final = can't be reassigned after construction (like C# readonly)
    private final int attackBonus;

    // Constructor — same idea as C#/Python __init__, but named after the class
    public Weapon(String name, int attackBonus) {
        this.name = name;             // "this" disambiguates field vs parameter, like C# and Python self
        this.attackBonus = attackBonus;
    }

    // Getter — in Java you write these manually. C# would just write: public int AttackBonus { get; }
    public int getAttackBonus() {
        return attackBonus;
    }

    // Implementing the interface method — @Override is optional but good practice
    // (same as C# override keyword, Python doesn't require anything)
    @Override
    public String getName() {
        return name;
    }

    @Override
    public void use(Player player) {
        player.equipWeapon(this);
        System.out.println("You equipped the " + name + ". Attack +" + attackBonus + "!");
    }

    @Override
    public String getDescription() {
        return name + " (+" + attackBonus + " attack)";
    }
}
