# Topic 4: Java Program Compilation and Execution

## Source File Rules

Java source files use the `.java` extension.

Example:

- source file: `Hello.java`
- compiled file: `Hello.class`

## Compilation Steps

1. Write source code in a `.java` file
2. Compile it using `javac`
3. Run the class using `java`

Commands:

```bash
javac Hello.java
java Hello
```

## What Happens During Compilation

- The compiler reads the source code
- It checks syntax and type rules
- It generates bytecode in a `.class` file

## What Happens During Execution

- The class loader loads the `.class` file
- Bytecode verification checks safety and correctness
- The JVM executes the bytecode

## Class Name and File Name

- If a class is declared `public`, the file name must match the class name
- If the class is not `public`, the file name can differ, but matching names is still good practice

## Comments in Java

Java supports three common types of comments:

### Single-line comment

```java
// This is a comment
```

### Multi-line comment

```java
/* This
   is a multi-line comment */
```

### Documentation comment

```java
/** This is a Javadoc comment */
```

## Command-Line Arguments

Values can be passed to `main(String[] args)` from the terminal.

Example:

```bash
java CommandLineArgsDemo Alice 22 Dhaka
```

Then:

- `args[0]` is `Alice`
- `args[1]` is `22`
- `args[2]` is `Dhaka`

## Study Goal for This Topic

After this topic, you should be able to:

- compile a Java file
- run a Java class
- explain bytecode
- explain the role of class loading and verification
- use comments and command-line arguments
