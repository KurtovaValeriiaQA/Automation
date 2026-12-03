package org.example;

public class Main2 {
    void main(){

        Cat cat = new Cat("FirstCst", 1);
        Cat cat2 = new Cat("SecondCat", 2);

        Dog dog = new Dog("FirstDog", 3);
        Dog dog2 = new Dog("SecondDog", 4);

        String firstCatInfo = cat.printInfo("Dosya", 5);
        String secondCatInfo = cat2.printInfo("Frosya", 7);

        String firstDogInfo = dog.printInfo("Tuzik", 6);
        String secondDogInfo = dog2.printInfo("Valetik", 10);

        cat.makeSound();
        cat2.makeSound();

        dog.makeSound();
        dog2.makeSound();

        Animal[] animals = {cat, cat2, dog, dog2};
        String[] informations = {firstCatInfo, secondCatInfo,firstDogInfo, secondDogInfo};
        for (int i = 0; i < animals.length; i++){
            System.out.println(animals[i].makeSound());
            System.out.println(informations[i]);
            }

        }

    }
