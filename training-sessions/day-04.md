
# Day 04 - Java Data Types, Type Conversion and Scanner Class

## Overview

On Day 04 of my ExcelR training, I learned about Java data types, type conversion, and the Scanner class. The session focused on understanding how Java stores different types of data, how values are converted between data types, and how to accept user input through the Scanner class.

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
| byte | 1 byte | Small integer values |
| short | 2 bytes | Short integer values |
| int | 4 bytes | Integer values |
| long | 8 bytes | Large integer values |
| float | 4 bytes | Decimal values |
| double | 8 bytes | Double-precision decimal values |
| char | 2 bytes | Single UTF-16 code unit |
| boolean | JVM-dependent | True or false values |

### 3. Non-Primitive Data Types

Non-primitive data types store references to objects.

Examples:
- String
- Arrays
- Classes
- Interfaces

### 4. Type Conversion in Java

Type conversion means converting a value from one data type to another.

Java supports two main types of primitive numeric conversion.

#### A. Implicit Type Conversion (Widening)

Implicit conversion happens automatically when a compatible smaller data type is converted into a larger data type.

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

The decimal portion is lost during this conversion.

### 5. Difference Between Implicit and Explicit Conversion

| Implicit Conversion | Explicit Conversion |
|---|---|
| Automatic conversion | Manual conversion |
| Also called widening | Also called narrowing |
| No casting required | Casting required |
| Generally preserves information | May cause data loss |
| Example: int to double | Example: double to int |

### 6. Scanner Class in Java

The Scanner class is used to take input from the user through the keyboard.

It belongs to the `java.util` package.

#### Importing Scanner

```java
import java.util.Scanner;
```

#### Creating a Scanner Object

```java
Scanner sc = new Scanner(System.in);
```

Here:
- `Scanner` is the class name.
- `sc` is the object reference.
- `System.in` takes input from the keyboard.

#### Common Scanner Methods

| Method | Purpose |
|---|---|
| nextInt() | Reads an integer |
| nextDouble() | Reads a double value |
| nextFloat() | Reads a float value |
| nextLong() | Reads a long value |
| next() | Reads a single word |
| nextLine() | Reads an entire line |
| nextBoolean() | Reads a boolean value |

#### Example: Taking User Input

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your percentage: ");
        double percentage = sc.nextDouble();

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Percentage: " + percentage);

        sc.close();
    }
}
```

#### Sample Output

```text
Enter your name: Ravi
Enter your age: 21
Enter your percentage: 85.5

Name: Ravi
Age: 21
Percentage: 85.5
```

#### Important Point: next() vs nextLine()

- `next()` reads input only until the first space.
- `nextLine()` reads the complete line, including spaces.

Example:

```java
String name = sc.next();
String fullName = sc.nextLine();
```

**Important:** After using `nextInt()` or another token-based method, a leftover newline may affect the next `nextLine()` call. Use an extra `sc.nextLine()` to consume it when needed.

## Practical Learning

During this session, I learned and practiced:

- Understanding primitive and non-primitive data types.
- Declaring and initializing variables.
- Understanding implicit type conversion.
- Performing explicit type casting.
- Identifying data loss during narrowing conversion.
- Importing and using the Scanner class.
- Creating Scanner objects.
- Taking integer, decimal and string input.
- Understanding different Scanner methods.
- Displaying user input using System.out.println().

## Key Learnings

- Java provides eight primitive data types.
- Every variable must have a declared data type.
- Implicit conversion happens automatically.
- Explicit conversion requires type casting.
- Scanner is used to accept user input.
- Scanner belongs to the java.util package.
- Different Scanner methods read different input types.

## Outcome

Developed a basic understanding of Java data types, type conversion and user input handling using the Scanner class. Gained practical knowledge of declaring variables, performing type casting and creating interactive Java programs.

## Status

Completed
