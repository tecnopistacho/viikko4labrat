package viikko4.lab;

public class Bike extends Vehicle {
    private Double avgSpeedKmh;

    public Bike(String name, Double s) {
        super(name);
        this.avgSpeedKmh = s;

        if (s == null || s <= 0) {
            throw new IllegalArgumentException("Väärä arvo!");
        }
    }

    public Double travelTimeHours(Double km) {
        if (km == null || km <= 0) {
            throw new IllegalArgumentException("Väärä arvo!");
        }
        return km / this.avgSpeedKmh;
    }
}