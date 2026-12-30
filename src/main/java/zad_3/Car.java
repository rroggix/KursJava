package zad_3;

public class Car {
    private final String marka;
    private final String model;
    private final int rok;
    private int przebieg;
    private static int liczbaWszystkichAut = 0;

    public Car(String marka, String model, int rok) {
        this.marka = marka;
        this.model = model;
        this.rok = rok;

        liczbaWszystkichAut++;
    }

    public Car(Car car) {
        this(car.marka, car.model, car.rok);
        this.przebieg = car.przebieg;
    }

    public static int getTotalCarsCreated() {
        return liczbaWszystkichAut;
    }

    public Car drive(int km) {
        if (km > 0) {
            przebieg += km;
        }
        return this;
    }

    public String getDescription() {
        return marka + " " + model + " " + rok + " " + przebieg;
    }

    public int getRok() {
        return rok;
    }

    public int getPrzebieg() {
        return przebieg;
    }
}
