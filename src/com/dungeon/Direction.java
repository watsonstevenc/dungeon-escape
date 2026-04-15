package com.dungeon;

// Java enums are much more powerful than in C# or C++ — they can have fields and methods.
// This enum represents the four cardinal directions and knows its own opposite.
public enum Direction {
    NORTH, SOUTH, EAST, WEST;

    // Unlike C#/C++ enums, Java enums can have methods
    public Direction opposite() {
        switch (this) {
            case NORTH: return SOUTH;
            case SOUTH: return NORTH;
            case EAST:  return WEST;
            case WEST:  return EAST;
            default: throw new IllegalStateException("Unknown direction");
        }
    }

    // Parse a string like "north" → Direction.NORTH, or return null
    // In Java, null is used where C# would use nullable (Direction?) or Python would return None
    public static Direction fromString(String s) {
        switch (s.toLowerCase()) {
            case "north": case "n": return NORTH;
            case "south": case "s": return SOUTH;
            case "east":  case "e": return EAST;
            case "west":  case "w": return WEST;
            default: return null;  // Java has null like C++, but no null-safety operators like C#
        }
    }
}
