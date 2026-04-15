package com.dungeon;

public class Potion implements Item {

    private final String name;
    private final int healAmount;

    public Potion(String name, int healAmount) {
        this.name = name;
        this.healAmount = healAmount;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void use(Player player) {
        player.heal(healAmount);
        System.out.println("You drink the " + name + " and restore " + healAmount + " HP!");
    }

    @Override
    public String getDescription() {
        return name + " (heals " + healAmount + " HP)";
    }
}
