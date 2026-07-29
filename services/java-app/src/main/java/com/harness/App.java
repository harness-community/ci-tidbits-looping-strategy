package com.harness;

public class App {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        App app = new App();
        System.out.println("Java App — Harness CI Looping Strategy Tidbit");
        System.out.println("add(2, 3) = " + app.add(2, 3));
        System.out.println("subtract(5, 2) = " + app.subtract(5, 2));
        System.out.println("multiply(4, 3) = " + app.multiply(4, 3));
    }
}
