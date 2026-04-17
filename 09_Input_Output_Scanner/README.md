# Topic 9: Input and Output in Java

## Input with Scanner

`Scanner` is a predefined Java class used to take user input from the keyboard.

It belongs to the `java.util` package, so it must be imported before use.

```java
import java.util.Scanner;
```

## Creating a Scanner Object

```java
Scanner input = new Scanner(System.in);
```

## Common Scanner Methods

- `nextLine()` for text
- `nextInt()` for integer input
- `nextFloat()` for float input
- `nextDouble()` for double input
- `nextBoolean()` for boolean input

## Output with System.out.println()

Java uses:

- `System.out.print()`
- `System.out.println()`
- `System.out.printf()`

to display output on the console.

## About `System`

`System` is a predefined class from the `java.lang` package. It provides standard input and output streams.

- `System.in` for input
- `System.out` for output

## Important Scanner Notes

- import the class first
- create the object before reading input
- use the correct input method for the expected data type
- close the scanner when finished in simple console programs

## Study Goal for This Topic

After this topic, you should be able to:

- take input using `Scanner`
- display output using `System.out.println()`
- choose the correct scanner method for each data type
