package zad2;

public class Electronics extends Product {

    private int warranty;

    public Electronics(String name, double price, String category, int warranty) {
        super(name, price, category);
        this.warranty = warranty;
    }

    public int getWarranty() {
        return warranty;
    }

    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }

    @Override
    public void getDescription() {
        System.out.println(getName() + " " + getPrice() + " " + getCategory() + " " + getWarranty());
    }
}
