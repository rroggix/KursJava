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
        showBill(products, prices, quantities);
    }

    public static int enterNameSurname(Scanner scanner, String shopName) {
        System.out.println("Enter name: ");
        String name = scanner.nextLine();
        System.out.println("Enter age: ");
        int age = scanner.nextInt();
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

    public static void showBill(String[] products, double[] prices, int[] quantities) {
        double suma = 0;
        for (int i = 0; i < products.length; i++) {
            double amount = Calculator.multiply((prices[i]), quantities[i]);
            System.out.println(products[i] + " x " + quantities[i] + " = " + amount + " zł");
            suma += amount;
        }
        discount(suma);
    }

    public static void discount(double suma) {
        if (suma > 100) {
            System.out.println("Amount before discount: " + suma);
            double sale = Calculator.multiply(suma, 0.1);
            double result = Calculator.subtract(suma, sale);
            System.out.println("Amount after discount(10%): " + result);
        }
    }
}
