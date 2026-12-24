# Polynomial-Calculator-Java

A Java 11 command-line polynomial calculator organized under the `poly` package (`src/poly/`), supporting parsing, addition, subtraction, multiplication, and polynomial long division.

## Project Structure

- `.gitignore`
- `README.md`
- `src/poly/Main.java`
- `src/poly/Polynomial.java`
- `src/poly/Term.java`

## Requirements

- JDK 11+ (`javac` and `java` in `PATH`)

## Compile & Run

    mkdir -p out
    javac -d out src/poly/*.java
    java -cp out poly.Main

## Sample Output

    P1: 3.0x^5+2.0x-5.0
    P2: 1.0x^2-4.0x+1.0
    Sum: 3.0x^5-2.0x-4.0+1.0x^2
    Difference: 3.0x^5+6.0x-6.0-1.0x^2
    Product: 3.0x^7-12.0x^6+3.0x^5+2.0x^3-13.0x^2+22.0x-5.0
    Quotient: 3.0x^3+12.0x^2+45.0x+168.0

## GitHub Topics

`java` · `java-11` · `polynomial` · `calculator` · `oop` · `cli`

## Notes

- Output terms follow insertion/merging order rather than descending exponent sort.
- Compiling with default `javac` may print an `unchecked` note due to raw `ArrayList` usage in `add`/`subtract`.
