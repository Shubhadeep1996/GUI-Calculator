# Complex Calculator

A desktop calculator built with Java Swing.

## Author

- Shubhadeep Naskar

## Overview

This project provides a GUI calculator with a dark-themed interface and the following operations:

- Basic arithmetic: addition, subtraction, multiplication, division
- Decimal input
- Sign toggle (`+/-`)
- Percentage (`%`)
- Integer to binary conversion (`BIN`)
- Clear/reset (`CLR`)

The app runs as a standalone Java desktop window.

## Tech Stack

- Java
- Swing (`JFrame`, `JPanel`, `JButton`, `JTextField`)

## Project Structure

- `Calculator.java` - Main application class and entry point.

## Requirements

- JDK 8 or newer
- `javac` and `java` available in your terminal PATH

## How to Run

From the project folder:

```bash
javac Calculator.java
java Calculator
```

On PowerShell (same commands):

```powershell
javac .\Calculator.java
java Calculator
```

## Button Behavior

- `CLR`: Resets display and internal calculator state.
- `+/-`: Negates the current display value.
- `%`: Divides current display value by 100.
- `+`, `-`, `x`, `/`: Stores first operand and selected operator.
- `=`: Computes result using stored operator and current value.
- `.`: Adds decimal point (only one per number).
- `BIN`: Converts current value to binary if it is a valid 32-bit integer.

## Binary Conversion Rules

When `BIN` is pressed:

- Non-integers display `INTEGER ONLY`
- Values outside 32-bit signed integer range display `OUT OF RANGE`
- Valid integers display as `BIN: <binary_digits>`

## Error Handling

The calculator displays user-friendly messages for common errors:

- `MATH ERROR` (for example, division by zero)
- `INVALID INPUT`
- `ERROR` (fallback for unexpected issues)

After an error, internal state is reset for the next calculation.

## Notes

- The display is non-editable; input is button-driven.
- Results are formatted to remove trailing decimal `.0` for whole numbers when possible.
- The current implementation performs one operation at a time (it does not evaluate full expressions with precedence).

## License

This project is licensed under the Apache License 2.0. See [LICENSE](LICENSE) for details.
