package com.toyrobot;

import com.toyrobot.command.CommandParser;
import com.toyrobot.service.Simulation;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

/**
 * Entry point for the Toy Robot application.
 * Reads commands from a file (passed as argument) or from standard input (interactive mode).
 */
public class Application {

    private final Simulation simulation;

    public Application(Simulation simulation) {
        this.simulation = simulation;
    }

    public void run(InputStream inputStream) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            reader.lines().forEach(this::processLine);
        } catch (IOException e) {
            System.err.println("Error reading input: " + e.getMessage());
        }
    }

    public void runInteractive() {
        System.out.println("Toy Robot Simulator — enter commands (Ctrl+D to exit):");
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String line;
            while ((line = reader.readLine()) != null) {
                processLine(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading input: " + e.getMessage());
        }
    }

    private void processLine(String line) {
        CommandParser.parse(line).ifPresent(cmd -> cmd.execute(simulation));
    }

    public static void main(String[] args) {
        Application app = new Application(new Simulation());

        if (args.length > 0) {
            Path filePath = Path.of(args[0]);
            if (!Files.exists(filePath)) {
                System.err.println("File not found: " + filePath);
                System.exit(1);
            }
            try (InputStream is = Files.newInputStream(filePath)) {
                app.run(is);
            } catch (IOException e) {
                System.err.println("Error reading file: " + e.getMessage());
                System.exit(1);
            }
        } else {
            app.runInteractive();
        }
    }
}
