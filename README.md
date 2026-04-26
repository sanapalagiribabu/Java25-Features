# Java 25 
Download JDK 25 : https://www.oracle.com/java/technologies/downloads/

Now, let's dive into each feature of with some hands-on code examples to make things clear and practical.

## Features

 - Instance Main Methods (JEP 512)
 - Compact Source Files
 - Module Import Declarations (JEP 511)
 - Flexible Constructor Bodies
 - Scoped Values
 - Key Derivation Function API (JEP 510)

## Instance Main Methods:

Traditionally in Java, your entry point is a static main method
 - **Problem**: Static main methods can't access instance fields directly.
 - Now in Java 25, no longer needed public static void main(String[] args) for simple programs. You can write main without static, public, or even String[] args of upi don't need them.

## Compact Source Files

Now in Java 25 , You can write a standalone Java source file without explicitly declaring a class
The compiler automatically wraps your methods and variables inside a hidden "unnamed" class behind the scenes.

### IO Helper Class

The IO helper class in Java 25 provides build-in methods for console input and output, making simple programs more readable and less verbose.
Key methods include:
- IO.println(Object o) --> prints the object followed by a new line
- IO.print(Object o) --> prints without a newline.
- IO.readln() --> reads a line of text from the console and returns it as a String.
- IO.readInt() --> reads an integer input from the user.
- IO.readDouble() --> reads a double input from the user.

## Modular Import Declarations:
This feature adds a new way to import all packages that a module exports by using import module <modulename>, This helps reduce the need to write many import statements for individual packages, especially from modular libraries.

For example, if all the classes belong to java.base Or java.logging, you could now do something like:

`import module java.base;
import module java.sql;
import module java.logging;`

## Flexible Constructor Bodies:
- **Problem:** Traditionally, in java, if a constructor calls another constructor (this(..)) or a super class constructor (super (...)), it must be the very first statement.
This restriction sometimes makes constructor logic less flexible.

To overcome this issue Java 25 introduces Flexible Constructor Bodies. You can now write more flexible constructor code around this(...) or super(...). Allows for better initialization logic and more readable constructors.


