package repositories;

import Model.Pump;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PumpRepository {

    private final List<Pump> pumps = new ArrayList<>();

    public void addPump(Pump pump) {
        pumps.add(pump);
    }

    public Optional<Pump> getPumpById(String id) {
        return pumps.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public List<Pump> getAllPumps() {
        return new ArrayList<>(pumps);
    }

    public void removePump(Pump pump) {
        pumps.remove(pump);
    }
}
