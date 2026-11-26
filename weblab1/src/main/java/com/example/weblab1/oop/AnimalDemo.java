package com.example.weblab1.oop;

import java.util.List;

public class AnimalDemo {
    public static void main(String[] args) {
        List<Animal> animals = List.of(
                new Dog("Шарик"),
                new Cat("Мурка"),
                new Cow("Буренка")
        );

        for (Animal animal : animals) {
            System.out.println(animal.getName() + ": "
                    + animal.makeSound());
        }

        Dog dog = new Dog("Рекс");
        System.out.println(dog.getName() + " " + dog.train());


    }
}