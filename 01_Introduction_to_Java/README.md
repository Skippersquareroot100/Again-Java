# Topic 1: Introduction to Java

## What is Java?

Java is a high-level, class-based, object-oriented programming language. It was designed to be readable, secure, and portable. The most famous idea behind Java is:

`Write Once, Run Anywhere`

That means Java programs are compiled into bytecode, and that bytecode can run on any system that has a Java Virtual Machine (JVM).

## Short History

- Java was developed at Sun Microsystems.
- The project began in 1991.
- Important team members included James Gosling, Mike Sheridan, and Patrick Naughton.
- The language was publicly released in 1995.
- Sun Microsystems was later acquired by Oracle in 2010.

## Name Origin

- The original project team was known as the Green Team.
- The language was first called `Oak`.
- Because of trademark issues, the name was changed to `Java`.

## Why Java Became Popular

- Platform independent
- Object-oriented
- Good standard library
- Strong memory management
- Widely used in software, web backends, enterprise systems, and Android development

## Categories of Java

- Core Java: basic language, OOP, collections, exceptions, I/O
- Advanced Java: web, enterprise, database connectivity, servlets, frameworks
- Android Java: Java concepts used in Android app development

## Basic Structure of a Java Program

```java
class HelloJava {
    public static void main(String[] args) {
        System.out.println("Hello");
    }
}
```

## Main Method Breakdown

- `public`: JVM must be able to access the method from outside the class
- `static`: the method can run without creating an object
- `void`: the method does not return a value
- `main`: special method name recognized as the entry point
- `String[] args`: stores command-line arguments

## Important Notes

- File names usually match the public class name.
- Java is case-sensitive.
- Every program starts execution from the `main()` method.

## Study Goal for This Topic

After finishing this topic, you should be able to:

- explain what Java is
- describe its history in a correct and simple way
- identify the purpose of the `main()` method
- write and run a basic Java program
