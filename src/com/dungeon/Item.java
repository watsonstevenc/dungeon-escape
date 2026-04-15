package com.dungeon;

// In Java, an interface defines a contract — any class that "implements" it must provide these methods.
// This is like C# interfaces. In Python you'd rely on duck typing instead.
//
// Unlike C# abstract classes, interfaces in Java (before Java 8) had NO implementation.
// Since Java 8, interfaces CAN have default methods (like C# interface defaults).
public interface Item {

    // Every Item must have a name — implementors must provide this method
    String getName();

    // Every Item must be usable — what it does depends on the concrete class
    void use(Player player);

    // A default method — provided here so implementors don't have to override it.
    // Added in Java 8. Before that, you needed an abstract class for shared behavior.
    default String getDescription() {
        return "A mysterious item called " + getName();
    }
}
