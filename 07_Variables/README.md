# Topic 7: Variables in Java

## What Is a Variable?

A variable is a name given to a memory location used to store data.

Example:

```java
int marks = 90;
```

## Rules for Naming Variables

- can use letters, digits, `_`, and `$`
- cannot start with a digit
- cannot contain spaces
- cannot use Java keywords such as `class`, `int`, or `public`
- variable names are case-sensitive

Examples:

- valid: `age`, `studentName`, `total_marks`, `$rate`
- invalid: `2name`, `student name`, `class`

## Types of Variables

### Local Variable

Declared inside a method, constructor, or block.

### Instance Variable

Declared inside a class but outside methods. Each object gets its own copy.

### Static Variable

Declared with the `static` keyword. Shared by all objects of the class.

## Final Variables

If a variable is declared with `final`, its value cannot be changed after assignment.

Example:

```java
final double PI = 3.14159;
```

## Study Goal for This Topic

After this topic, you should be able to:

- write valid variable names
- identify local, instance, and static variables
- explain the difference between instance and static data
