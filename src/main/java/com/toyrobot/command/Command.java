package com.toyrobot.command;

import com.toyrobot.service.Simulation;

/**
 * Functional interface for all robot commands.
 * Each command receives the simulation context and performs its action.
 */
@FunctionalInterface
public interface Command {
    void execute(Simulation simulation);
}
