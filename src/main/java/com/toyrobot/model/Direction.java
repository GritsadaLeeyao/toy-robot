package com.toyrobot.model;

/**
 * Represents the four cardinal directions the robot can face.
 * Directions are ordered clockwise to simplify LEFT/RIGHT rotation.
 */
public enum Direction {
    NORTH(0, 1),
    EAST(1, 0),
    SOUTH(0, -1),
    WEST(-1, 0);

    private final int dx;
    private final int dy;

    private static final Direction[] VALUES = values();

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int dx() { return dx; }
    public int dy() { return dy; }

    public Direction left() {
        return VALUES[(ordinal() + 3) % 4];
    }

    public Direction right() {
        return VALUES[(ordinal() + 1) % 4];
    }
}
