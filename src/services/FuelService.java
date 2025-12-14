package services;

import Model.FuelTank;
import Model.FuelTransaction;
import Model.Pump;
import Model.User;
import java.math.BigDecimal;

public class FuelService {

    private final AuditService auditService = new AuditService();

    /**
     * Starts a refuel transaction.
     */
    public FuelTransaction startRefuel(Pump pump, User attendant, BigDecimal meterStart) {
        FuelTransaction txn = new FuelTransaction(
                java.util.UUID.randomUUID().toString(),
                null,  // vehicle can be assigned later
                pump,
                attendant,
                meterStart
        );
        auditService.log("FuelTransaction", "Started transaction " + txn);
        return txn;
    }

    /**
     * Completes a refuel transaction and updates tank.
     */
    public void completeRefuel(FuelTransaction txn, BigDecimal meterEnd) {
        txn.complete(meterEnd);
        // update tank level
        FuelTank tank = txn.getPump().getTank();
        tank.removeFuel(txn.getLitersDelivered());
        auditService.log("FuelTransaction", "Completed transaction " + txn);
    }
}
