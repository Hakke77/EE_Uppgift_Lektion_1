package com.hakim.demo_1;

public class Main {
    public static void main(String[] args) {
        SwitchTest st = new SwitchTest();
        st.test();

        IAnimal cat = new Cat("The cat");
        IAnimal dog = new Dog("The dog");

        AnimalUtil util = new AnimalUtil();
        util.checkAnimalType(cat);
        util.checkAnimalType(dog);

        System.out.println(cat.getName() + " says: " + cat.getSound());
        System.out.println(dog.getName() + " says: " + dog.getSound());

    }
}