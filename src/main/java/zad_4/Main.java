package zad_4;

public class Main {
    public static void main(String[] args) {
        Station station = new Station("Gdansk");

        double[] pomiary = {-2.5, 4.0, 80.0, -6.0, 7.5, 3.0, 1.0, 0.0};

        for (double temp : pomiary) {
            station.addReading(temp);
        }

        System.out.println(station.getReport());

        station.addReading(4.5);
        System.out.println(station.getReport());
    }
}
