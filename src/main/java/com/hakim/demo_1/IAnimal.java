package com.hakim.demo_1;

public sealed interface IAnimal permits IMammal, IReptile {
    String getName();
    String getSound();
}