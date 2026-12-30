# Polynomial calculator

A Java Swing calculator for polynomials in one variable. University project for the Fundamental Programming Techniques course, 2022.

It can add, subtract, multiply, divide, differentiate and integrate. You type polynomials as text, for example `3x^2+2x-1`, and a regular expression splits the text into terms.

## Code structure

- `model`: `Monome` and `Polynome` hold the data, `ConvPoli` parses text, `Operations` does the maths.
- `view`: the Swing window.
- `controller`: connects the buttons to the operations.
- `src/test`: a JUnit 5 class for each operation.

![Class diagram](docs/class-diagram.png)

## Run it

The windows are IntelliJ `.form` files, and IntelliJ compiles them into the classes. Run the app from IntelliJ IDEA, not from the Maven command line.

1. Open the folder in IntelliJ IDEA with JDK 17.
2. Run `controller.Main`.

`mvn test` compiles the code and runs the JUnit classes.

The full write-up is in [docs/documentation.pdf](docs/documentation.pdf).
