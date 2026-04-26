package org.karthiworks.iohelper;

public class IOHelper {

    static void main(String[] args) {
        IO.println("IO println");
        IO.print("IO print");
        IO.println("Enter Name:");
        String name = IO.readln();
        IO.println("Hello, " + name);


    }
}
