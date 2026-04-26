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

## Scoped Values:
A ScopedValue is a new feature in Java that allows you to share immutable data across methods within a thread and, optionally, its child threads, without having to pass the data explicitly everywhere.

It is designed to be simpler and more efficient than ThreadLocal, avoiding common pitfalls like memory leaks.

Scoped values have a limited lifetime: once the scope ends, the binding automatically disappears, ensuring safe and predictable usage.

For example Suppose you want to pass a user name to multiple threads or methods. You might try ThreadLocal like below

`ThreadLocal<String> currentUser = new ThreadLocal<>();
currentUser.set("Alice");
new Thread ( () --> {
    currentUser.set("Alice");
    System.out.println("User 1:" + currentUser.get());
}).start();
new Thread ( () --> {
currentUser.set("Alice");
System.out.println("User 2:" + currentUser.get());
}).start();`

Problems with ThreadLocal:
- you must manually set and clear values
- Can leak memory if not cleared
- Child threads don't automatically inherit values.

Solution: Scoped Values
Scoped Values in Java 25 are like ThreadLocal on steriods:
- They provide a temporary, scoped value for a block of code.
- Child threads automatically see the value\
- Once the scope ends, the value disappears automatically

## Key Derivation Function API:
A Key Dervivation Function (KDF) is a cryptographic function that takes some initial key material (like password, secret, or shared key) and derives a new secure cryptographic key from it

Why it matters:
- You don't want to use raw passwords or weak keys directly for encryption.
- KDFs stretch and strengthen the key material, making it safe for cryptograpy.

Common Use Cases:
- Encrypting files with a password - each file can have a secure key derived from your password
- Secure communication - generate session keys for client-server communication
- Cloud Storage - one root key can derive many keys for different files, improving security

In Java 25, the KDF API lets you do this cleanly and safely, for example using PBKDF2 with HMAC SHA-256


