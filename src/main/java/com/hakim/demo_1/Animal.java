package com.hakim.demo_1;

public sealed interface Animal permits Dog, Cat {
    String getName();
    String getSound();
}