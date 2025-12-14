package Model;

import Model.Enum.FuelType;
import java.math.BigDecimal;

/**
 * Represents a fuel storage tank.
 * Demonstrates encapsulation, composition, and use of enums.
 */
public class FuelTank {
    private final String id;
    private String name;
    private final FuelType type;
    private BigDecimal capacityL;
    private BigDecimal currentLevelL;

    public FuelTank(String id, String name, FuelType type, BigDecimal capacityL) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.capacityL = capacityL;
        this.currentLevelL = BigDecimal.ZERO;
    }

    public BigDecimal getCurrentLevel() {
        return currentLevelL;
    }

    public void addFuel(BigDecimal liters) {
        this.currentLevelL = this.currentLevelL.add(liters);
    }

    public void removeFuel(BigDecimal liters) {
        this.currentLevelL = this.currentLevelL.subtract(liters);
    }

    // ====== GETTERS ======
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public FuelType getType() {
        return type;
    }

    public BigDecimal getCapacityL() {
        return capacityL;
    }

    // Optional setter if you want to update the name
    public void setName(String name) {
        this.name = name;
    }

    // Optional setter if you want to update the capacity
    public void setCapacityL(BigDecimal capacityL) {
        this.capacityL = capacityL;
    }
}
