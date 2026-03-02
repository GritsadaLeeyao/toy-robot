package com.toyrobot;

import com.toyrobot.model.Position;
import com.toyrobot.model.Table;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class TableTest {

    private final Table table = Table.standard();

    @ParameterizedTest
    @CsvSource({"0,0", "4,4", "2,3", "0,4", "4,0"})
    void validPositions(int x, int y) {
        assertTrue(table.isValidPosition(new Position(x, y)));
    }

    @ParameterizedTest
    @CsvSource({"-1,0", "0,-1", "5,0", "0,5", "5,5", "-1,-1", "10,10"})
    void invalidPositions(int x, int y) {
        assertFalse(table.isValidPosition(new Position(x, y)));
    }

    @Test
    void invalidDimensionsThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Table(0, 5));
        assertThrows(IllegalArgumentException.class, () -> new Table(5, -1));
    }
}
