package Model;

import java.math.BigDecimal;
import java.time.Instant;
import Model.Enum.TransactionStatus;

/**
 * Represents a fuel transaction.
 * Demonstrates encapsulation, static fields, and business logic.
 */
public class FuelTransaction {
    private final String id;
    private final Vehicle vehicle;
    private final Pump pump;
    private final User attendant;
    private BigDecimal meterStart;
    private BigDecimal meterEnd;
    private BigDecimal litersDelivered;
    private TransactionStatus status;
    private Instant startedAt;
    private Instant endedAt;

    public FuelTransaction(String id, Vehicle vehicle, Pump pump, User attendant, BigDecimal meterStart) {
        this.id = id;
        this.vehicle = vehicle;
        this.pump = pump;
        this.attendant = attendant;
        this.meterStart = meterStart;
        this.status = TransactionStatus.IN_PROGRESS;
        this.startedAt = Instant.now();
    }

    public void complete(BigDecimal meterEnd) {
        this.meterEnd = meterEnd;
        this.litersDelivered = meterEnd.subtract(meterStart);
        this.endedAt = Instant.now();
        this.status = TransactionStatus.COMPLETED;
    }

    // ====== GETTERS ======
    public String getId() {
        return id; // ✅ This was missing
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Pump getPump() {
        return pump;
    }

    public User getAttendant() {
        return attendant;
    }

    public BigDecimal getMeterStart() {
        return meterStart;
    }

    public BigDecimal getMeterEnd() {
        return meterEnd;
    }

    public BigDecimal getLitersDelivered() {
        return litersDelivered;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public Instant getStartedAt() {
        return startedAt;
    }

    public Instant getEndedAt() {
        return endedAt;
    }
}
