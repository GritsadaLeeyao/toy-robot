# Toy Robot Simulator

A console application simulating a toy robot moving on a 5×5 table top.

## Requirements

- **Java 17+**
- **Maven 3.8+**

## Build & Run

```bash
# Build the project
mvn clean package

# Run with a command file
java -jar target/toy-robot-1.0.0.jar testdata/example_a.txt

# Run in interactive mode (type commands, Ctrl+D to exit)
java -jar target/toy-robot-1.0.0.jar
```

## Run Tests

```bash
mvn test
```

## Commands

| Command            | Description                                      |
|--------------------|--------------------------------------------------|
| `PLACE X,Y,F`     | Place robot at (X,Y) facing F (NORTH/SOUTH/EAST/WEST) |
| `MOVE`             | Move one unit forward in the current direction   |
| `LEFT`             | Rotate 90° counter-clockwise                     |
| `RIGHT`            | Rotate 90° clockwise                             |
| `REPORT`           | Print current position and direction             |

## Design

The solution follows a clean separation of concerns:

- **`model/`** — Immutable domain objects (`Direction`, `Position`, `Robot`, `Table`)
- **`command/`** — Parsing and command pattern (`Command`, `CommandParser`)
- **`service/`** — Simulation logic that validates and applies state changes
- **`Application`** — Entry point handling file or stdin input

### Key Design Decisions

1. **Immutable models** — `Position`, `Robot`, and `Table` are Java `record` types. State transitions create new instances rather than mutating, which prevents bugs and makes reasoning about state straightforward.

2. **Functional Command pattern** — `Command` is a `@FunctionalInterface`, and simple commands (MOVE, LEFT, RIGHT, REPORT) are method references. No need for separate command classes.

3. **Boundary validation in Simulation** — The `Simulation` class is the single place where boundary checks happen. Models stay pure; the service enforces constraints.

4. **Direction rotation via ordinal math** — LEFT and RIGHT are computed using modular arithmetic on the enum ordinal, avoiding maps or switch statements.

## Test Data

Pre-built command files are in `testdata/`:

- `example_a.txt` — Expected output: `0,1,NORTH`
- `example_b.txt` — Expected output: `0,0,WEST`
- `example_c.txt` — Expected output: `3,3,NORTH`
- `edge_cases.txt` — Tests invalid commands, boundary prevention, and re-placement
