package com.example.Devopscie2;



import java.util.Scanner;

public class App {

    private int unusedField = 100;

    public int add(int a, int b) {
        int unusedValue = 50;
        return a + b;
    }

    public int subtract(int a, int b) {
        if (a > b) {
            return a - b;
        } else {
            return a - b;
        }
    }

    public void emptyMethod() {
    }

    public void printResult() {
        System.out.println("Calculation complete");
        System.out.println("Calculation complete");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Simple Calculator");
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));

        if (b != 0) {
            System.out.println("Division: " + (a / b));
        } else {
            System.out.println("Division: Cannot divide by zero");
        }

        sc.close();
    }
}

