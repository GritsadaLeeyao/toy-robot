package com.toyrobot.model;

/**
 * Represents the table surface with boundary validation.
 */
public record Table(int width, int height) {

    public Table {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Table dimensions must be positive");
        }
    }

    public static Table standard() {
        return new Table(5, 5);
    }

    public boolean isValidPosition(Position position) {
        return position.x() >= 0 && position.x() < width
            && position.y() >= 0 && position.y() < height;
    }
}
