# Topic 2: JDK, JRE, and JVM

## Overview

These three terms are fundamental in Java:

- `JDK` = Java Development Kit
- `JRE` = Java Runtime Environment
- `JVM` = Java Virtual Machine

They are related, but they are not the same thing.

## JDK

The JDK is used for Java development. It contains the tools needed to write, compile, and run Java programs.

Typical contents of JDK:

- Java compiler (`javac`)
- Java launcher (`java`)
- debugger and other development tools
- JRE

In simple form:

`JDK = tools + JRE`

## JRE

The JRE is used to run Java programs. It provides the libraries and runtime components needed for execution.

In simple form:

`JRE = JVM + supporting libraries`

## JVM

The JVM is the engine that runs Java bytecode. It loads classes, verifies bytecode, manages memory, and executes instructions.

Responsibilities of JVM:

- load class files
- verify bytecode
- execute bytecode
- manage memory
- provide platform independence

## Relationship

The relationship can be visualized like this:

`JVM inside JRE inside JDK`

## Why This Matters

- If you want to develop Java programs, install JDK.
- If you only want to run Java programs, JRE is the runtime concept you need.
- The JVM is what makes Java portable across different systems.

## Study Goal for This Topic

After this topic, you should be able to:

- define JDK, JRE, and JVM
- explain their differences
- describe how they work together
