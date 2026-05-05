package com.ven.main.Model;

public class Cat extends Pet {

    private int numberOfLives;

    public Cat(String name, int age, int numberOfLives) {
        super(name, age);
        this.numberOfLives = numberOfLives;
    }

    public int getNumberOfLives() {
        return this.numberOfLives;
    }

    public void setCatNumberOfLives(int newNumberOfLives) {
        this.numberOfLives = newNumberOfLives;
    }

    @Override
    public void makeSound() {
        System.out.println("Meooowww!");
        System.out.println("Your pet cat, " + super.getPetName() + ", is making a sound.");
    }

    @Override
    public void play() {
        System.out.println("Boiiiink! Boiiiink!");
        System.out.println("Your pet cat, " + super.getPetName() + ", is making a playing.");
    }

    @Override
    public String toString() {
        return "Cat Name: " + super.getPetName() + " | Age: " + super.getPetAge();
    }
}
