package com.hakim.demo_1;

public class SwitchTest {

    public void test() {
        int day = 2;

        // Regular switch statement
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            default:
                System.out.println("Unknown day");
                break;
        }
        System.out.println(day);

        // Switch to enhanced switch here
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            default -> System.out.println("Unknown day");
        }
    }

    public static void main(String[] args) {
        SwitchTest st = new SwitchTest();
        st.test();
    }
}