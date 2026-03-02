package com.toyrobot;

import com.toyrobot.command.CommandParser;
import com.toyrobot.model.Table;
import com.toyrobot.service.Simulation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class IntegrationTest {

    private ByteArrayOutputStream outputStream;
    private Simulation simulation;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        simulation = new Simulation(Table.standard(), new PrintStream(outputStream));
    }

    private void execute(String... commands) {
        for (String cmd : commands) {
            CommandParser.parse(cmd).ifPresent(c -> c.execute(simulation));
        }
    }

    private String[] outputLines() {
        String out = outputStream.toString().trim();
        return out.isEmpty() ? new String[0] : out.split("\\R");
    }

    @Test
    void commandsBeforePlaceAreIgnored() {
        execute("MOVE", "LEFT", "RIGHT", "REPORT", "PLACE 2,2,NORTH", "REPORT");
        assertEquals("2,2,NORTH", outputLines()[0]);
        assertEquals(1, outputLines().length);
    }

    @Test
    void invalidCommandsAreSkipped() {
        execute("PLACE 0,0,NORTH", "FOOBAR", "JUMP", "", "REPORT");
        assertEquals("0,0,NORTH", outputLines()[0]);
    }

    @Test
    void multipleReports() {
        execute("PLACE 0,0,NORTH", "REPORT", "MOVE", "REPORT", "MOVE", "REPORT");
        String[] lines = outputLines();
        assertEquals(3, lines.length);
        assertEquals("0,0,NORTH", lines[0]);
        assertEquals("0,1,NORTH", lines[1]);
        assertEquals("0,2,NORTH", lines[2]);
    }

    @Test
    void fullTableTraversal() {
        execute(
            "PLACE 0,0,EAST",
            "MOVE", "MOVE", "MOVE", "MOVE",
            "LEFT",
            "MOVE", "MOVE", "MOVE", "MOVE",
            "REPORT"
        );
        assertEquals("4,4,NORTH", outputLines()[0]);
    }

    @Test
    void rePlacementMidSequence() {
        execute(
            "PLACE 0,0,NORTH",
            "MOVE", "MOVE",
            "PLACE 3,3,SOUTH",
            "MOVE",
            "REPORT"
        );
        assertEquals("3,2,SOUTH", outputLines()[0]);
    }

    @Test
    void multipleBoundaryBounces() {
        execute(
            "PLACE 0,0,SOUTH",
            "MOVE", "MOVE", "MOVE",
            "REPORT"
        );
        assertEquals("0,0,SOUTH", outputLines()[0]);
    }

    @Test
    void spin360() {
        execute(
            "PLACE 2,2,NORTH",
            "LEFT", "LEFT", "LEFT", "LEFT",
            "REPORT"
        );
        assertEquals("2,2,NORTH", outputLines()[0]);
    }
}
