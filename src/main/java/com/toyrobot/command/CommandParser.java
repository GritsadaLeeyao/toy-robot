package com.toyrobot.command;

import com.toyrobot.model.Direction;
import com.toyrobot.model.Position;
import com.toyrobot.model.Robot;
import com.toyrobot.service.Simulation;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Parses raw input strings into executable Command objects.
 * Returns Optional.empty() for invalid or unrecognised input.
 */
public final class CommandParser {

    private static final Pattern PLACE_PATTERN =
            Pattern.compile("^PLACE\\s+(\\d+)\\s*,\\s*(\\d+)\\s*,\\s*(NORTH|SOUTH|EAST|WEST)$",
                    Pattern.CASE_INSENSITIVE);

    private CommandParser() {}

    public static Optional<Command> parse(String input) {
        if (input == null || input.isBlank()) {
            return Optional.empty();
        }

        String trimmed = input.trim().toUpperCase();

        return switch (trimmed) {
            case "MOVE"   -> Optional.of(Simulation::move);
            case "LEFT"   -> Optional.of(Simulation::turnLeft);
            case "RIGHT"  -> Optional.of(Simulation::turnRight);
            case "REPORT" -> Optional.of(Simulation::report);
            default       -> parsePlaceCommand(trimmed);
        };
    }

    private static Optional<Command> parsePlaceCommand(String input) {
        Matcher matcher = PLACE_PATTERN.matcher(input);
        if (!matcher.matches()) {
            return Optional.empty();
        }

        int x = Integer.parseInt(matcher.group(1));
        int y = Integer.parseInt(matcher.group(2));
        Direction direction = Direction.valueOf(matcher.group(3));
        Robot robot = new Robot(new Position(x, y), direction);

        return Optional.of(sim -> sim.place(robot));
    }
}
