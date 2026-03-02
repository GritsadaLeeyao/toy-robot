package com.toyrobot;

import com.toyrobot.command.CommandParser;
import com.toyrobot.command.Command;
import com.toyrobot.model.*;
import com.toyrobot.service.Simulation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class CommandParserTest {

    private ByteArrayOutputStream outputStream;
    private Simulation simulation;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        simulation = new Simulation(Table.standard(), new PrintStream(outputStream));
    }

    @Test
    void parsePlaceCommand() {
        Optional<Command> cmd = CommandParser.parse("PLACE 1,2,NORTH");
        assertTrue(cmd.isPresent());
        cmd.get().execute(simulation);
        simulation.report();
        assertEquals("1,2,NORTH", outputStream.toString().trim());
    }

    @Test
    void parsePlaceCaseInsensitive() {
        Optional<Command> cmd = CommandParser.parse("place 3,4,south");
        assertTrue(cmd.isPresent());
        cmd.get().execute(simulation);
        simulation.report();
        assertEquals("3,4,SOUTH", outputStream.toString().trim());
    }

    @Test
    void parsePlaceWithSpaces() {
        Optional<Command> cmd = CommandParser.parse("PLACE 1 , 2 , EAST");
        assertTrue(cmd.isPresent());
        cmd.get().execute(simulation);
        simulation.report();
        assertEquals("1,2,EAST", outputStream.toString().trim());
    }

    @Test
    void parseMoveCommand() {
        assertTrue(CommandParser.parse("MOVE").isPresent());
    }

    @Test
    void parseLeftCommand() {
        assertTrue(CommandParser.parse("LEFT").isPresent());
    }

    @Test
    void parseRightCommand() {
        assertTrue(CommandParser.parse("RIGHT").isPresent());
    }

    @Test
    void parseReportCommand() {
        assertTrue(CommandParser.parse("REPORT").isPresent());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"INVALID", "PLACE", "PLACE 1,2", "PLACE 1,2,NORTHEAST", "PLACE a,b,NORTH", "   "})
    void invalidInputReturnsEmpty(String input) {
        assertTrue(CommandParser.parse(input).isEmpty());
    }
}
