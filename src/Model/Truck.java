package Model;

import Model.Enum.VehicleType;
import java.math.BigDecimal;

/**
 * Represents a Truck vehicle.
 * Subclass of Vehicle demonstrating inheritance and polymorphism.
 */
public class Truck extends Vehicle {

    public Truck(String id, String regNumber) {
        super(id, regNumber, VehicleType.TRUCK);
    }

    @Override
    public BigDecimal maxRefill() {
        return BigDecimal.valueOf(200); // Maximum liters for a truck
    }
}
