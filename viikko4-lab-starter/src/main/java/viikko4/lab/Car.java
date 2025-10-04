package viikko4.lab;

public class Car extends Vehicle {
    private Double avgSpeedKmh;

    public Car(String name, Double s) {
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