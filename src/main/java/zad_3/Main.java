package zad_3;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("BMW", "M3", 2026);
        Car car1 = new Car("Opel", "Astra", 2010);
        Car car2 = new Car("Audi", "A3", 2018);

        int przebieg = 0;
        int liczbaAut = 0;

        Car car3 = new Car(car);
        car.drive(120).drive(80);
        car1.drive(600);
        car2.drive(1000);
        car3.drive(500);

        Car[] cars = {car, car1, car2, car3};
        Car najwiekszyPrzebieg = cars[0];
        for (Car carr : cars) {
            System.out.println(carr.getDescription());

            przebieg += carr.getPrzebieg();

            if (carr.getRok() < 2015 || carr.getPrzebieg() > 10000) {
                liczbaAut++;
            }
            if (carr.getPrzebieg() > najwiekszyPrzebieg.getPrzebieg()) {
                najwiekszyPrzebieg = carr;
            }
        }

        System.out.println("Przeglad " + liczbaAut);
        System.out.println("Laczny przebieg " + przebieg);
        System.out.println("Najwiekszy przebieg " + najwiekszyPrzebieg.getDescription());
        System.out.println("Utworzono samochodow " + Car.getTotalCarsCreated());
    }
}
