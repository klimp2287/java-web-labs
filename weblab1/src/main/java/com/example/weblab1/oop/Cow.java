package com.example.weblab1.oop;

public class Cow extends Animal {

    public Cow(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Му!";
    }

}
