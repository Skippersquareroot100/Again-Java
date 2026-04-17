# Topic 8: Type Casting in Java

## What Is Type Casting?

Type casting means converting one data type into another.

## Two Main Types

### Implicit Casting

Also called widening conversion.

- smaller type to larger type
- done automatically by the compiler

Example:

```java
int a = 10;
double b = a;
```

### Explicit Casting

Also called narrowing conversion.

- larger type to smaller type
- must be written manually

Example:

```java
double x = 10.5;
int y = (int) x;
```

In this example, the decimal part is removed.

## Why Type Casting Is Important

- lets different data types work together
- needed when precision or range changes
- common in arithmetic and user input handling

## Risks of Narrowing

Explicit casting can lose data.

Example:

- `10.9` becomes `10`
- a very large `long` may not fit safely inside an `int`

## Study Goal for This Topic

After this topic, you should be able to:

- define type casting
- explain widening and narrowing
- perform both kinds of casting in Java
