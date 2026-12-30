package zad_4;

public class Station {

    private final String city;
    private final double[] temperature;
    private int numberOfSavedMeasurements;

    public Station(String city) {
        this.city = city;
        temperature = new double[7];
        numberOfSavedMeasurements = 0;
    }

    public boolean addReading(double temp) {
        if (temp < -50 || temp > 50) {
            return false;
        }

        if (numberOfSavedMeasurements < 7) {
            temperature[numberOfSavedMeasurements] = temp;
            numberOfSavedMeasurements++;
        } else {
            for (int i = 0; i < 6; i++) {
                temperature[i] = temperature[i + 1];
            }
            temperature[6] = temp;
        }
        return true;
    }

    public double getAverage() {
        double suma = 0;
        for (int i = 0; i < numberOfSavedMeasurements; i++) {
            suma += temperature[i];
        }
        return suma / numberOfSavedMeasurements;
    }

    public double getMaxTemperature() {
        double max = 0;
        for (int i = 0; i < numberOfSavedMeasurements; i++) {
            if (temperature[i] > max) {
                max = temperature[i];
            }
        }
        return max;
    }

    public int getMroz() {
        int number = 0;
        for (int i = 0; i < numberOfSavedMeasurements; i++) {
            if (temperature[i] < 0) {
                number++;
            }
        }
        return number;
    }

    public String getReport() {
        if (numberOfSavedMeasurements == 0) {
            return city + " brak pomiarow";
        }
        StringBuilder pomiary = new StringBuilder();

        for (int i = 0; i < numberOfSavedMeasurements; i++) {
            pomiary.append(temperature[i]);
        }

        return city + " Srednia " + getAverage() + " Najcieplej " + getMaxTemperature() + " Dni z mrozem " + getMroz();
    }
}
