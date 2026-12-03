package org.example;

public class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String makeSound(){
        return "Some sound";
    }
    public String printInfo(String name, int age){
        return ("Name: " + name +  ", age: " + age);
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        if (age < 0){
            System.out.println("Invalid age");
        }
        this.age = age;
    }
}
