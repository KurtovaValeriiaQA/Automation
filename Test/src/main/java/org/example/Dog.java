package org.example;

public class Dog extends Animal{
    private String breed;

    public Dog(String name, int age){
        super(name, age);
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String makeSound(){
        return "Woof";
    }

    public String fetch(String name){
        return name + "brings pipe";
    }
}
