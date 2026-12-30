
# Day 04 - Java Data Types and Type Conversion

## Overview

On Day 04 of my ExcelR training, I learned about Java data types and type conversion. The session focused on understanding how Java stores different types of data in variables and how values can be converted from one data type to another.

## Topics Covered

### 1. Introduction to Java Data Types

A data type defines the type of value that a variable can store.

Java data types are mainly divided into two categories:

1. Primitive Data Types
2. Non-Primitive Data Types

### 2. Primitive Data Types in Java

Java provides eight primitive data types.

| Data Type | Size | Description |
|---|---|---|
| byte | 1 byte | Stores small integer values |
| short | 2 bytes | Stores short integer values |
| int | 4 bytes | Stores integer values |
| long | 8 bytes | Stores large integer values |
| float | 4 bytes | Stores decimal values |
| double | 8 bytes | Stores high-precision decimal values |
| char | 2 bytes | Stores a single UTF-16 code unit |
| boolean | JVM-dependent | Stores true or false |

### 3. Non-Primitive Data Types

Non-primitive data types are used to store references to objects.

Examples:
- String
- Arrays
- Classes
- Interfaces

### 4. Type Conversion in Java

Type conversion means converting a value from one data type to another.

Java supports two main types of primitive type conversion:

#### A. Implicit Type Conversion (Widening)

Implicit conversion happens automatically when a smaller compatible data type is converted into a larger data type.

Example:

```java
int number = 100;
double result = number;

System.out.println(result);
```

Output:
```text
100.0
```

Common widening conversion sequence:

```text
byte → short → int → long → float → double
```

Note: char can also be converted to int, long, float and double.

Advantages:
- No explicit casting required.
- Generally avoids loss of information.
- Makes compatible conversions easier.

#### B. Explicit Type Conversion (Narrowing)

Explicit conversion requires the programmer to specify the target data type using casting.

Example:

```java
double price = 99.99;
int result = (int) price;

System.out.println(result);
```

Output:
```text
99
```

Advantages:
- Allows conversion to smaller data types.
- Gives the programmer control over conversion.

Disadvantages:
- May cause data loss.
- Decimal values can be truncated.
- Values outside the target type's range may produce unexpected results.

### 5. Difference Between Implicit and Explicit Conversion

| Implicit Conversion | Explicit Conversion |
|---|---|
| Automatic conversion | Manual conversion |
| Also called widening | Also called narrowing |
| No casting required | Casting required |
| Generally preserves information | May lose information |
| Example: int to double | Example: double to int |

## Practical Learning

During this session, I explored:

- Different primitive data types in Java.
- Difference between primitive and non-primitive data types.
- Memory sizes of primitive data types.
- Declaring and initializing variables.
- Implicit type conversion.
- Explicit type conversion.
- Type casting between numeric data types.
- Understanding possible data loss during narrowing conversion.

## Key Learnings

- Java is a strongly typed programming language.
- Every variable has a defined data type.
- Java provides eight primitive data types.
- Widening conversion generally happens automatically.
- Narrowing conversion requires explicit casting.
- Explicit conversion can result in data loss.

## Outcome

Developed a foundational understanding of Java data types and type conversion. Learned how Java handles different data values and how implicit and explicit casting are used while working with variables.

## Status

Completed
