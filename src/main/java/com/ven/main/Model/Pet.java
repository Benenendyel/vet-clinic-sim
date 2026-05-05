package com.ven.main.Model;

public abstract class Pet {

    private String name;
    private int age;

    public Pet(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getPetName() {
        return this.name;
    }

    public int getPetAge() {
        return this.age;
    }

    public void setPetName(String newName) {
        this.name = newName;
    }

    public void setPetAge(int newAge) {
        this.age = newAge;
    }

    // abstract methods
    public abstract void makeSound();

    public abstract void play();

    public String toString() {
        return "Pet Name: " + this.name + " | Age: " + this.age;
    }
}
