package com.example.weblab1.oop;

public class Dog extends Animal implements Trainable {

    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Гав!";
    }

    @Override
    public String train() {
        return "выполняет команду «Сидеть»";
    }
}