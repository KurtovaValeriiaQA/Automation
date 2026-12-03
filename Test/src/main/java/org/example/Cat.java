package org.example;

public class Cat extends Animal{
    private boolean isIndoor;

    public Cat(String name, int age) {
        super(name, age);
    }

    public boolean isIndoor() {
        return isIndoor;
    }

    public void setIndoor(boolean indoor) {
        isIndoor = indoor;
    }

    public String makeSound(){
        return "Meoy";
    }
}
