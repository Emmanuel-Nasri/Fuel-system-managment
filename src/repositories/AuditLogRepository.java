package repositories;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class AuditLogRepository {

    private final List<String> logs = new ArrayList<>();

    public void addLog(String entity, String action) {
        logs.add(Instant.now() + " - " + entity + ": " + action);
    }

    public List<String> getAllLogs() {
        return new ArrayList<>(logs);
    }
}
