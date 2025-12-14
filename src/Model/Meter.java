package Model;


/**
 * Represents a fuel meter.
 * Demonstrates composition and encapsulation.
 */
public class Meter {
    private final String id;
    private String type;
    private int pulsePerLiter;
    private double lastReading;


    public Meter(String id, String type, int pulsePerLiter) {
        this.id = id;
        this.type = type;
        this.pulsePerLiter = pulsePerLiter;
        this.lastReading = 0.0;
    }


    public double readVolume(int pulses) {
        this.lastReading = (double)pulses / pulsePerLiter;
        return this.lastReading;
    }
}