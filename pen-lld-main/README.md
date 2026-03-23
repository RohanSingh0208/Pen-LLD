# Pen LLD Project

A simple console-based Pen implementation using Java and basic Object-Oriented principles.

## Features
- **Start/Close State**: The pen must be started (opened) before writing.
- **Ink Management**: Writing consumes ink. The pen tracks remaining ink level.
- **Refill**: Restores ink to 100% capacity.
- **Simple Output**: Informative console messages for every action (e.g., "Pen opened", "Ink finished").

## Class Diagram

```text
+-----------------------+
|          Pen          |
+-----------------------+
| - String brand        |
| - int inkLevel        |
| - boolean isOpen      |
+-----------------------+
| + start()             |
| + close()             |
| + write(String text)  |
| + refill()            |
+-----------------------+
```

## Class Structure
- `Pen`: The core class managing ink level, brand, and state.
- `Main`: A simple entry point to test and demonstrate all features.

## How to Run
1. Open your terminal and go to the `src` folder:
   ```bash
   cd pen-lld/src
   ```
2. Compile all the java files:
   ```bash
   javac com/penlld/*.java
   ```
3. Run the application:
   ```bash
   java com.penlld.Main
   ```

## Requirements
- Java SDK installed.
- Standard Command Line/Terminal.
