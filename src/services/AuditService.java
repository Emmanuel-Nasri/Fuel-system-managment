package services;

import java.time.Instant;

public class AuditService {
    /**
     * Logs an action performed by a user or system.
     * @param entity the entity affected
     * @param action description of action
     */
    public void log(String entity, String action) {
        System.out.println(Instant.now() + " - " + entity + ": " + action);
    }
}
