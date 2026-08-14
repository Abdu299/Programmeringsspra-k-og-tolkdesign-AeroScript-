# AeroScript

AeroScript is a small **domain-specific programming language (DSL)** for describing drone missions and flight behavior.  
The project was built as part of programming-language and interpreter-design work and demonstrates how a custom language can be defined, parsed, validated and type-checked.

AeroScript programs are written in `.aero` files and use readable commands such as `move`, `ascend`, `turn`, `return to base`, and event reactions such as `on obstacle` or `on low battery`.

## Features

AeroScript supports:

- Named mission/execution blocks
- Chaining between mission blocks using `->`
- Nested executions
- Event-driven reactions:
  - `on obstacle`
  - `on low battery`
  - `on message [...]`
- Drone actions:
  - `move to`
  - `move by`
  - `turn right/left by`
  - `ascend by`
  - `descend by`
  - `descend to ground`
  - `return to base`
- Speed and duration modifiers
- Points and coordinates
- Random numbers and ranges
- Arithmetic expressions
- Comments
- Syntax-error handling
- Static type checking

Example:

```text
-> MissionControl {

    on message [launch] -> TakeOff

    TakeOff {
        ascend by 20
        move to point (50, 50)
        on low battery -> EmergencyLanding
    } -> Explore

    Explore {
        move to point (random[0, 100], random[0, 100]) at speed 10
        on obstacle -> TakeOff
    } -> ReturnHome

    ReturnHome { return to base }
    EmergencyLanding { descend to ground }
}
```

## How It Works

AeroScript follows a typical language-processing pipeline:

```text
.aero source file
      ↓
ANTLR Lexer
      ↓
ANTLR Parser
      ↓
Parse Tree
      ↓
Type Checker
      ↓
Validated AeroScript program
```

The grammar is defined in:

```text
src/main/antlr/AeroScript.g4
```

ANTLR generates the lexer, parser and visitor classes from this grammar.

`TypeChecker.java` walks the parsed program and checks that commands receive valid values. For example:

- `move to` requires a **point**
- `move by` requires a **number**
- `turn`, `ascend` and `descend` require numbers
- speed and time values must be numbers
- arithmetic operations can only be performed on numbers

## Technologies

- **Java**
- **ANTLR 4**
- **Gradle**
- **ANTLR Visitor Pattern**
- **JLine**
- **JUnit 5**
- **Shadow Gradle Plugin**

## Project Structure

```text
aeroscript 3/
├── src/main/antlr/
│   └── AeroScript.g4          # Language grammar
│
├── src/main/java/no/uio/aeroscript/
│   ├── Main.java              # Program entry point
│   ├── runtime/
│   │   ├── TypeChecker.java   # Static type checking
│   │   └── Typen.java
│   ├── ast/                   # AST-related classes
│   ├── error/                 # Parser/type errors
│   └── type/                  # Language value types
│
├── src/test/resources/
│   └── program.aero           # Example AeroScript program
│
└── build.gradle
```

## Run the Project

### 1. Clone the repository

```bash
git clone https://github.com/Abdu299/Programmeringsspraak-og-tolkdesign-AeroScript.git
cd Programmeringsspraak-og-tolkdesign-AeroScript/"aeroscript 3"
```

### 2. Build the project

macOS/Linux:

```bash
./gradlew build
```

Windows:

```bash
gradlew.bat build
```

The Gradle build automatically generates the ANTLR lexer and parser.

### 3. Run an AeroScript file

An example program is included in `src/test/resources/program.aero`.

macOS/Linux:

```bash
./gradlew run --args="src/test/resources/program.aero"
```

Windows:

```bash
gradlew.bat run --args="src/test/resources/program.aero"
```

You can replace the path with another `.aero` file.

## Purpose

The project demonstrates core concepts used when designing programming languages, including **grammar design, lexical analysis, parsing, parse trees, visitor-based processing, type systems, error handling and Gradle-based code generation**.
