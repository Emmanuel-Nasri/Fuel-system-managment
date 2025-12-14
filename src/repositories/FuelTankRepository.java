package repositories;

import Model.FuelTank;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FuelTankRepository {

    private final List<FuelTank> tanks = new ArrayList<>();

    public void addTank(FuelTank tank) {
        tanks.add(tank);
    }

    public Optional<FuelTank> getTankById(String id) {
        return tanks.stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    public List<FuelTank> getAllTanks() {
        return new ArrayList<>(tanks);
    }

    public void removeTank(FuelTank tank) {
        tanks.remove(tank);
    }
}
