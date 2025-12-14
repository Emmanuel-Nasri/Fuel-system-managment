package repositories;

import Model.FuelTransaction;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FuelTransactionRepository {

    private final List<FuelTransaction> transactions = new ArrayList<>();

    public void addTransaction(FuelTransaction txn) {
        transactions.add(txn);
    }

    public Optional<FuelTransaction> getTransactionById(String id) {
        return transactions.stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    public List<FuelTransaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }

    public void removeTransaction(FuelTransaction txn) {
        transactions.remove(txn);
    }
}
