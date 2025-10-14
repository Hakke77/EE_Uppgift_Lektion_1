package com.hakim.demo_1;

public final class Dog implements IMammal, Animal {
    private String name;

    public Dog(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getSound() {
        return "Woof Woof!";
    }
}