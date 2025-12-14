package Model;

import Model.Enum.VehicleType;
import java.math.BigDecimal;

/**
 * Abstract class representing a vehicle.
 * Demonstrates abstraction, inheritance, and polymorphism.
 */
public abstract class Vehicle {
    protected final String id;
    protected final String regNumber;
    protected final VehicleType type;

    public Vehicle(String id, String regNumber, VehicleType type) {
        this.id = id;
        this.regNumber = regNumber;
        this.type = type;
    }

    /**
     * Returns the maximum refill capacity for this vehicle.
     * Must be implemented by subclasses.
     */
    public abstract BigDecimal maxRefill();

    // Getters
    public String getId() { return id; }
    public String getRegNumber() { return regNumber; }
    public VehicleType getType() { return type; }
}
