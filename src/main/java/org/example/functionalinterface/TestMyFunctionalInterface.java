package org.example.functionalinterface;

public class TestMyFunctionalInterface {
    public static void main(String[] args) {
        MyFunctionalInterface test = (name) -> System.out.println("Hello, " + name);

        test.sayHello("Rao");
    }
}
