package org.example;

import java.util.Scanner;

public class Shop {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj imie i nazwisko: ");
        String nameSurname = scanner.nextLine();
        System.out.println("Hello " + nameSurname);
    }
}
