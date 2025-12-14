package Model;

import Model.Enum.VehicleType;
import java.math.BigDecimal;

/**
 * Represents a Car vehicle.
 * Subclass of Vehicle demonstrating inheritance and polymorphism.
 */
public class Car extends Vehicle {

    public Car(String id, String regNumber) {
        super(id, regNumber, VehicleType.CAR);
    }

    @Override
    public BigDecimal maxRefill() {
        return BigDecimal.valueOf(60); // Maximum liters for a car
    }
}
