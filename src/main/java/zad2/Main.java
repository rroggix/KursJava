package zad2;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Product[] products = {new Electronics("Phone", 2000, "Neeew", 12),
                new FoodProduct("Food", 30, "Hamburger", LocalDate.of(2021, 11, 18)),
                new Electronics("Phone2", 3000, "Stary", 6),
                new FoodProduct("Food1", 10, "Cheeseburger", LocalDate.of(2020, 10, 15)),
                new Electronics("Phone3", 500, "Neeeeew", 24)};

        for (Product product : products) {
            product.getDescription();
        }
    }
}
