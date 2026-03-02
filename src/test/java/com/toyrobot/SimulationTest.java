package com.toyrobot;

import com.toyrobot.model.*;
import com.toyrobot.service.Simulation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class SimulationTest {

    private ByteArrayOutputStream outputStream;
    private Simulation simulation;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        simulation = new Simulation(Table.standard(), new PrintStream(outputStream));
    }

    private String output() {
        return outputStream.toString().trim();
    }

    private void placeAt(int x, int y, Direction d) {
        simulation.place(new Robot(new Position(x, y), d));
    }


    @Test
    void exampleA_placeMoveThenReport() {
        placeAt(0, 0, Direction.NORTH);
        simulation.move();
        simulation.report();
        assertEquals("0,1,NORTH", output());
    }

    @Test
    void exampleB_placeLeftThenReport() {
        placeAt(0, 0, Direction.NORTH);
        simulation.turnLeft();
        simulation.report();
        assertEquals("0,0,WEST", output());
    }

    @Test
    void exampleC_complexSequence() {
        placeAt(1, 2, Direction.EAST);
        simulation.move();
        simulation.move();
        simulation.turnLeft();
        simulation.move();
        simulation.report();
        assertEquals("3,3,NORTH", output());
    }

    @Nested
    class PlacementTests {

        @Test
        void validPlacement() {
            placeAt(0, 0, Direction.NORTH);
            assertTrue(simulation.isPlaced());
        }

        @Test
        void invalidPlacementIsIgnored() {
            placeAt(5, 5, Direction.NORTH);
            assertFalse(simulation.isPlaced());
        }

        @Test
        void negativeCoordinatesIgnored() {
            placeAt(-1, 0, Direction.EAST);
            assertFalse(simulation.isPlaced());
        }

        @Test
        void rePlacementUpdatesPosition() {
            placeAt(0, 0, Direction.NORTH);
            placeAt(3, 3, Direction.SOUTH);
            simulation.report();
            assertEquals("3,3,SOUTH", output());
        }

        @Test
        void invalidRePlacementKeepsOldPosition() {
            placeAt(0, 0, Direction.NORTH);
            placeAt(6, 6, Direction.SOUTH);
            simulation.report();
            assertEquals("0,0,NORTH", output());
        }
    }

    @Nested
    class BoundaryTests {

        @Test
        void preventFallNorth() {
            placeAt(0, 4, Direction.NORTH);
            simulation.move();
            simulation.report();
            assertEquals("0,4,NORTH", output());
        }

        @Test
        void preventFallSouth() {
            placeAt(0, 0, Direction.SOUTH);
            simulation.move();
            simulation.report();
            assertEquals("0,0,SOUTH", output());
        }

        @Test
        void preventFallEast() {
            placeAt(4, 0, Direction.EAST);
            simulation.move();
            simulation.report();
            assertEquals("4,0,EAST", output());
        }

        @Test
        void preventFallWest() {
            placeAt(0, 0, Direction.WEST);
            simulation.move();
            simulation.report();
            assertEquals("0,0,WEST", output());
        }

        @Test
        void validMoveAfterBlockedMove() {
            placeAt(4, 4, Direction.NORTH);
            simulation.move();
            simulation.turnRight();
            simulation.turnRight();
            simulation.move();
            simulation.report();
            assertEquals("4,3,SOUTH", output());
        }
    }

    @Nested
    class BeforePlacementTests {

        @Test
        void moveBeforePlaceIsIgnored() {
            simulation.move();
            assertFalse(simulation.isPlaced());
        }

        @Test
        void leftBeforePlaceIsIgnored() {
            simulation.turnLeft();
            assertFalse(simulation.isPlaced());
        }

        @Test
        void rightBeforePlaceIsIgnored() {
            simulation.turnRight();
            assertFalse(simulation.isPlaced());
        }

        @Test
        void reportBeforePlaceProducesNoOutput() {
            simulation.report();
            assertEquals("", output());
        }
    }
}
