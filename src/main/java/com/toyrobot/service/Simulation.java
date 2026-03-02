package com.toyrobot.service;

import com.toyrobot.model.Robot;
import com.toyrobot.model.Table;

import java.io.PrintStream;
import java.util.Optional;

/**
 * Core simulation engine that manages the robot's state on the table.
 * All mutating operations validate against table boundaries before applying.
 */
public class Simulation {

    private final Table table;
    private final PrintStream output;
    private Robot robot;

    public Simulation(Table table, PrintStream output) {
        this.table = table;
        this.output = output;
    }

    public Simulation() {
        this(Table.standard(), System.out);
    }

    public void place(Robot newRobot) {
        if (table.isValidPosition(newRobot.position())) {
            this.robot = newRobot;
        }
    }

    public void move() {
        if (!isPlaced()) return;

        Robot moved = robot.move();
        if (table.isValidPosition(moved.position())) {
            this.robot = moved;
        }
    }

    public void turnLeft() {
        if (!isPlaced()) return;
        this.robot = robot.turnLeft();
    }

    public void turnRight() {
        if (!isPlaced()) return;
        this.robot = robot.turnRight();
    }

    public void report() {
        if (!isPlaced()) return;
        output.println(robot.report());
    }

    public boolean isPlaced() {
        return robot != null;
    }

    public Optional<Robot> getRobot() {
        return Optional.ofNullable(robot);
    }
}
