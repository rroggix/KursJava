package zad2;

import java.time.LocalDate;

public class FoodProduct extends Product {

    private LocalDate expiryDate;

    public FoodProduct(String name, double price, String category, LocalDate expiryDate) {
        super(name, price, category);
        this.expiryDate = expiryDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    @Override
    public void getDescription() {
        System.out.println(getName() + " " + getPrice() + " " + getCategory() + " " + getExpiryDate());
    }
}
