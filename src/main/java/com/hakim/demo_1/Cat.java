package com.hakim.demo_1;

public final class Cat implements IMammal, Animal {
    private String name;

    public Cat(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getSound() {
        return "Meow!";
    }
}