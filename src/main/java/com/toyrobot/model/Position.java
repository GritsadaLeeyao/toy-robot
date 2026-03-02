package com.toyrobot.model;

/**
 * Immutable representation of a position on the table.
 */
public record Position(int x, int y) {

    public Position move(Direction direction) {
        return new Position(x + direction.dx(), y + direction.dy());
    }

    @Override
    public String toString() {
        return x + "," + y;
    }
}
