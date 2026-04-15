package com.dungeon;

import java.util.Random;

// A simple enemy class — no interface needed here, it's a concrete type
public class Enemy {

    private final String name;
    private int hp;                     // mutable — hp changes during combat
    private final int attackPower;
    private final int maxHp;

    // Java's Random class — like Python's random module or C#'s System.Random
    private static final Random random = new Random();

    public Enemy(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.attackPower = attackPower;
    }

    public String getName() { return name; }
    public int getHp()      { return hp; }
    public int getMaxHp()   { return maxHp; }

    public boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) hp = 0;
    }

    // Enemy attacks the player — returns the damage dealt
    public int attack(Player player) {
        // Random damage: 80–120% of attackPower (adds some variance)
        int damage = attackPower / 2 + random.nextInt(attackPower) + 1;
        player.takeDamage(damage);
        return damage;
    }

    public void printStatus() {
        System.out.println(name + ": " + hp + "/" + maxHp + " HP");
    }
}
