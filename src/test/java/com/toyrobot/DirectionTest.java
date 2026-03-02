package com.toyrobot;

import com.toyrobot.model.Direction;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class DirectionTest {

    @ParameterizedTest
    @CsvSource({
        "NORTH, WEST",
        "WEST,  SOUTH",
        "SOUTH, EAST",
        "EAST,  NORTH"
    })
    void turnLeft(Direction initial, Direction expected) {
        assertEquals(expected, initial.left());
    }

    @ParameterizedTest
    @CsvSource({
        "NORTH, EAST",
        "EAST,  SOUTH",
        "SOUTH, WEST",
        "WEST,  NORTH"
    })
    void turnRight(Direction initial, Direction expected) {
        assertEquals(expected, initial.right());
    }

    @Test
    void fullRotationLeftReturnsToOriginal() {
        Direction d = Direction.NORTH;
        for (int i = 0; i < 4; i++) d = d.left();
        assertEquals(Direction.NORTH, d);
    }

    @Test
    void fullRotationRightReturnsToOriginal() {
        Direction d = Direction.NORTH;
        for (int i = 0; i < 4; i++) d = d.right();
        assertEquals(Direction.NORTH, d);
    }
}
