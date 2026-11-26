package com.example.weblab1.oop;

public abstract class Animal {
    private final String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Каждое животное издает звук по-своему
    public abstract String makeSound();
}