package com.toyrobot.model;

/**
 * The toy robot that moves on the table.
 * Uses immutable state transitions — each action returns a new Robot or empty if invalid.
 */
public record Robot(Position position, Direction direction) {

    public Robot move() {
        return new Robot(position.move(direction), direction);
    }

    public Robot turnLeft() {
        return new Robot(position, direction.left());
    }

    public Robot turnRight() {
        return new Robot(position, direction.right());
    }

    public String report() {
        return position + "," + direction;
    }
}
