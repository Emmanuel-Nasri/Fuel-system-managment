package util;

/**
 * Generates simple incremental IDs per type.
 */
public final class IdGenerator {
    private static int userCount = 0;
    private static int tankCount = 0;
    private static int pumpCount = 0;
    private static int vehicleCount = 0;
    private static int txnCount = 0;

    private IdGenerator() {}

    public static String generateUserId() {
        userCount++;
        return String.format("U%03d", userCount);
    }

    public static String generateTankId() {
        tankCount++;
        return String.format("T%03d", tankCount);
    }

    public static String generatePumpId() {
        pumpCount++;
        return String.format("P%03d", pumpCount);
    }

    public static String generateVehicleId() {
        vehicleCount++;
        return String.format("V%03d", vehicleCount);
    }

    public static String generateTransactionId() {
        txnCount++;
        return String.format("TX%03d", txnCount);
    }
}
