package org.example;

import java.util.Scanner;

public class Shop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] products = {"Bread", "Milk", "Beer", "Cheese"};
        double[] prices = {4.50, 3.20, 6.00, 12.90};
        String shop = "NewShop";
        int age = enterNameSurname(scanner, shop);
        int[] quantities = getQuantities(scanner, products, age);
        divide(scanner, products, prices, quantities);
        scanner.close();
    }

    public static int enterNameSurname(Scanner scanner, String shopName) {
        System.out.println("Enter name: ");
        String name = scanner.nextLine();

        while (!name.matches("[a-zA-Z]+")) {
            System.out.println("Please enter a valid name:");
            name = scanner.nextLine();
        }

        System.out.println("Enter age: ");
        int age = scanner.nextInt();

        while (age <= 0) {
            System.out.println("Age must be greater than 0");
            age = scanner.nextInt();
        }

        System.out.println("Hello " + name + " " + age + " in " + shopName);
        return age;
    }

    public static int[] getQuantities(Scanner scanner, String[] products, int age) {
        int[] quantities = new int[products.length];

        for (int i = 0; i < products.length; i++) {

            if (products[i].equals("Beer") && age < 18) {
                System.out.println("You cannot buy beer – you must be at least 18 years old.");
                quantities[i] = 0;
                continue;
            }

            System.out.println("Enter number of products " + products[i] + ":");
            quantities[i] = scanner.nextInt();

            while (quantities[i] < 0) {
                System.out.println("Quantity cannot be less than 0. Please enter again: ");
                quantities[i] = scanner.nextInt();
            }
        }

        return quantities;
    }

    public static double showBill(String[] products, double[] prices, int[] quantities) {
        double suma = 0;
        for (int i = 0; i < products.length; i++) {
            double amount = Calculator.multiply((prices[i]), quantities[i]);
            System.out.println(products[i] + " x " + quantities[i] + " = " + amount + " zł");
            suma += amount;
        }
        suma = discount(suma);
        return suma;
    }

    public static double discount(double suma) {
        if (suma > 100) {
            System.out.println("Amount before discount: " + suma);
            double sale = Calculator.multiply(suma, 0.1);
            double result = Calculator.subtract(suma, sale);
            System.out.println("Amount after discount(10%): " + result);
            return result;
        }
        return suma;
    }

    public static void divide(Scanner scanner, String[] products, double[] prices, int[] quantities) {
        double suma = showBill(products, prices, quantities);
        System.out.println("\nEnter number of people:");
        int numberOfPeople = scanner.nextInt();

        while (numberOfPeople <= 0) {
            System.out.println("Number of people must be greater than 0. Try again:");
            numberOfPeople = scanner.nextInt();
        }

        System.out.println("Amount per person: " + Calculator.divide(suma, numberOfPeople) + " zł");
    }
}
