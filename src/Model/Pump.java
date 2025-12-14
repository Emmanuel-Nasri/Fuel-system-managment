package Model;

import Model.Enum.PumpStatus;

/**
 * Represents a fuel pump.
 * Demonstrates aggregation and encapsulation.
 */
public class Pump {
    private final String id;
    private int pumpNumber;
    private PumpStatus status;
    private FuelTank tank; // Aggregation

    public Pump(String id, int pumpNumber, FuelTank tank) {
        this.id = id;
        this.pumpNumber = pumpNumber;
        this.tank = tank;
        this.status = PumpStatus.OFF;
    }

    public void start() {
        this.status = PumpStatus.ON;
    }

    public void stop() {
        this.status = PumpStatus.OFF;
    }

    // ====== GETTERS ======
    public String getId() {
        return id;
    }

    public int getPumpNumber() {
        return pumpNumber;
    }

    public PumpStatus getStatus() {
        return status;
    }

    public FuelTank getTank() {
        return tank;
    }

    // Optional setter if you need to change the tank
    public void setTank(FuelTank tank) {
        this.tank = tank;
    }
}
