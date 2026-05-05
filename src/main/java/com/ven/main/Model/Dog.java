package com.ven.main.Model;

public class Dog extends Pet {

    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    public String getDogBreed() {
        return this.breed;
    }

    public void setDogBreed(String newBreed) {
        this.breed = newBreed;
    }

    @Override
    public void makeSound() {
        System.out.println("Arffff! Arrfff! Grrr!");
        System.out.println("Your pet dog, " + super.getPetName() + ", is making a sound.");
    }

    @Override
    public void play() {
        System.out.println("Boiiiink! Boiiiink!");
        System.out.println("Your pet dog, " + super.getPetName() + ", is making a playing.");
    }

    @Override
    public String toString() {
        return "Dog Name: " + super.getPetName() + " | Age: " + super.getPetAge();
    }
}
