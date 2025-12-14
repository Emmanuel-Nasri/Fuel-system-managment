package app;

import Model.*;
import Model.Enum.*;
import repositories.*;
import services.*;
import util.ConsoleUI;
import util.IdGenerator;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Fuel Management System CLI - Complete version
 */
public class MainCLI {

    private static final UserRepository userRepo = new UserRepository();
    private static final FuelTankRepository tankRepo = new FuelTankRepository();
    private static final PumpRepository pumpRepo = new PumpRepository();
    private static final VehicleRepository vehicleRepo = new VehicleRepository();
    private static final FuelTransactionRepository txnRepo = new FuelTransactionRepository();

    private static final AuthService authService = new AuthService(userRepo);

    private static User loggedInUser;

    public static void main(String[] args) {
        setupDefaultUsers();

        while (true) {
            ConsoleUI.header("FUEL MANAGEMENT SYSTEM - LOGIN");
            String username = ConsoleUI.readNonEmpty("Enter username (or 'exit' to quit)");
            String roleStr = ConsoleUI.readNonEmpty("Enter role (ADMIN / ATTENDANT)");

            UserRole role;
            try {
                role = UserRole.valueOf(roleStr.toUpperCase());
            } catch (IllegalArgumentException e) {
                ConsoleUI.error("Invalid role. Use ADMIN or ATTENDANT.");
                continue;
            }

            boolean success = authService.login(username, role);
            if (!success) {
                ConsoleUI.error("Role mismatch for existing user.");
                continue;
            }

            loggedInUser = authService.getLoggedInUser();
            ConsoleUI.info("Logged in as: " + loggedInUser.getUsername() + " (" + loggedInUser.getRole() + ")");

            if (role == UserRole.ADMIN) adminLoop();
            else attendantLoop();
        }
    }

    // =================== ADMIN LOOP ===================
    private static void adminLoop() {
        while (true) {
            ConsoleUI.header("ADMIN MENU");
            System.out.println("1. Create Fuel Tank");
            System.out.println("2. Create Pump");
            System.out.println("3. Refill Tank");
            System.out.println("4. Create Attendant");
            System.out.println("5. Create Vehicle");
            System.out.println("6. View Tanks");
            System.out.println("7. View Pumps");
            System.out.println("8. View Vehicles");
            System.out.println("9. View All Transactions");
            System.out.println("0. Logout");

            int choice = ConsoleUI.readInt("Enter choice");
            switch (choice) {
                case 0:
                    authService.logout();
                    ConsoleUI.info("Logged out.");
                    return;
                case 1: createFuelTank(); break;
                case 2: createPump(); break;
                case 3: refillTank(); break;
                case 4: createAttendant(); break;
                case 5: createVehicle(); break;
                case 6: viewTanks(); break;
                case 7: viewPumps(); break;
                case 8: viewVehicles(); break;
                case 9: viewAllTransactions(); break;
                default: ConsoleUI.error("Invalid choice.");
            }
        }
    }

    // =================== ATTENDANT LOOP ===================
    private static void attendantLoop() {
        while (true) {
            ConsoleUI.header("ATTENDANT MENU");
            System.out.println("1. Start Fuel Transaction");
            System.out.println("2. Complete Transaction");
            System.out.println("3. View My Transactions");
            System.out.println("0. Logout");

            int choice = ConsoleUI.readInt("Enter choice");
            switch (choice) {
                case 0:
                    authService.logout();
                    ConsoleUI.info("Logged out.");
                    return;
                case 1: startTransaction(); break;
                case 2: completeTransaction(); break;
                case 3: viewMyTransactions(); break;
                default: ConsoleUI.error("Invalid choice.");
            }
        }
    }

    // =================== ADMIN FUNCTIONS ===================
    private static void createFuelTank() {
        ConsoleUI.header("CREATE FUEL TANK");
        String name = ConsoleUI.readNonEmpty("Tank name");
        FuelType type = readFuelType();
        BigDecimal capacity = ConsoleUI.readBigDecimal("Capacity in liters");

        FuelTank tank = new FuelTank(IdGenerator.generateTankId(), name, type, capacity);
        tankRepo.addTank(tank);
        ConsoleUI.info("Tank created with ID: " + tank.getId());
    }

    private static void createPump() {
        ConsoleUI.header("CREATE PUMP");
        int number = ConsoleUI.readInt("Pump number");
        viewTanks();
        String tankId = ConsoleUI.readNonEmpty("Attach to Tank ID");
        Optional<FuelTank> optTank = tankRepo.getTankById(tankId);
        if (optTank.isEmpty()) { ConsoleUI.error("Tank not found."); return; }

        Pump pump = new Pump(IdGenerator.generatePumpId(), number, optTank.get());
        pumpRepo.addPump(pump);
        ConsoleUI.info("Pump created with ID: " + pump.getId());
    }

    private static void refillTank() {
        ConsoleUI.header("REFILL TANK");
        viewTanks();
        String tankId = ConsoleUI.readNonEmpty("Tank ID to refill");
        Optional<FuelTank> optTank = tankRepo.getTankById(tankId);
        if (optTank.isEmpty()) { ConsoleUI.error("Tank not found."); return; }

        BigDecimal liters = ConsoleUI.readBigDecimal("Liters to add");
        optTank.get().addFuel(liters);
        ConsoleUI.info("Tank refilled.");
    }

    private static void createAttendant() {
        ConsoleUI.header("CREATE ATTENDANT");
        String name = ConsoleUI.readNonEmpty("Username");
        User user = new User(IdGenerator.generateUserId(), name, UserRole.ATTENDANT);
        userRepo.addUser(user);
        ConsoleUI.info("Attendant created with ID: " + user.getId());
    }

    private static void createVehicle() {
        ConsoleUI.header("CREATE VEHICLE");
        String typeStr = ConsoleUI.readNonEmpty("Vehicle type (CAR / TRUCK)");
        VehicleType type;
        try { type = VehicleType.valueOf(typeStr.toUpperCase()); }
        catch (IllegalArgumentException e) { ConsoleUI.error("Invalid type."); return; }

        String reg = ConsoleUI.readNonEmpty("Registration number");
        Vehicle vehicle;
        if (type == VehicleType.CAR) vehicle = new Car(IdGenerator.generateVehicleId(), reg);
        else vehicle = new Truck(IdGenerator.generateVehicleId(), reg);
        vehicleRepo.addVehicle(vehicle);
        ConsoleUI.info("Vehicle created with ID: " + vehicle.getId());
    }

    private static void viewTanks() {
        ConsoleUI.header("TANKS");
        List<FuelTank> tanks = tankRepo.getAllTanks();
        if (tanks.isEmpty()) { ConsoleUI.warn("No tanks found."); return; }
        tanks.forEach(t -> System.out.println(t.getId() + " | " + t.getName() + " | " + t.getType() + " | " + t.getCurrentLevel() + "/" + t.getCapacityL()));
    }

    private static void viewPumps() {
        ConsoleUI.header("PUMPS");
        List<Pump> pumps = pumpRepo.getAllPumps();
        if (pumps.isEmpty()) { ConsoleUI.warn("No pumps found."); return; }
        pumps.forEach(p -> System.out.println(p.getId() + " | Pump " + p.getPumpNumber() + " | Tank: " + p.getTank().getId() + " | Status: " + p.getStatus()));
    }

    private static void viewVehicles() {
        ConsoleUI.header("VEHICLES");
        List<Vehicle> vehicles = vehicleRepo.getAllVehicles();
        if (vehicles.isEmpty()) { ConsoleUI.warn("No vehicles found."); return; }
        vehicles.forEach(v -> System.out.println(v.getId() + " | " + v.getRegNumber() + " | " + v.getType()));
    }

    private static void viewAllTransactions() {
        ConsoleUI.header("ALL TRANSACTIONS");
        List<FuelTransaction> txns = txnRepo.getAllTransactions();
        if (txns.isEmpty()) { ConsoleUI.warn("No transactions found."); return; }
        txns.forEach(txn -> System.out.println(txn.getId() + " | Vehicle: " +
                (txn.getVehicle() != null ? txn.getVehicle().getRegNumber() : "N/A") +
                " | Liters: " + txn.getLitersDelivered() + " | Status: " + txn.getStatus()));
    }

    // =================== ATTENDANT FUNCTIONS ===================
    private static void startTransaction() {
        ConsoleUI.header("START TRANSACTION");
        viewVehicles();
        String vid = ConsoleUI.readNonEmpty("Vehicle ID");
        Optional<Vehicle> optVehicle = vehicleRepo.getVehicleById(vid);
        if (optVehicle.isEmpty()) { ConsoleUI.error("Vehicle not found."); return; }

        viewPumps();
        String pid = ConsoleUI.readNonEmpty("Pump ID");
        Optional<Pump> optPump = pumpRepo.getPumpById(pid);
        if (optPump.isEmpty()) { ConsoleUI.error("Pump not found."); return; }

        BigDecimal startMeter = ConsoleUI.readBigDecimal("Starting meter reading");
        FuelTransaction txn = new FuelTransaction(IdGenerator.generateTransactionId(), optVehicle.get(), optPump.get(), loggedInUser, startMeter);
        txnRepo.addTransaction(txn);
        ConsoleUI.info("Transaction started with ID: " + txn.getId());
    }

    private static void completeTransaction() {
        ConsoleUI.header("COMPLETE TRANSACTION");
        txnRepo.getAllTransactions().stream()
                .filter(txn -> txn.getAttendant().equals(loggedInUser) && txn.getStatus() == TransactionStatus.IN_PROGRESS)
                .forEach(txn -> System.out.println(txn.getId() + " | Vehicle: " + txn.getVehicle().getRegNumber()));

        String txId = ConsoleUI.readNonEmpty("Transaction ID");
        Optional<FuelTransaction> optTxn = txnRepo.getTransactionById(txId);
        if (optTxn.isEmpty()) { ConsoleUI.error("Transaction not found."); return; }

        BigDecimal endMeter = ConsoleUI.readBigDecimal("Ending meter reading");
        FuelTransaction txn = optTxn.get();
        txn.complete(endMeter);

        // Update tank
        txn.getPump().getTank().removeFuel(txn.getLitersDelivered());

        ConsoleUI.info("Transaction completed. Liters delivered: " + txn.getLitersDelivered());
    }

    private static void viewMyTransactions() {
        ConsoleUI.header("MY TRANSACTIONS");
        txnRepo.getAllTransactions().stream()
                .filter(txn -> txn.getAttendant().equals(loggedInUser))
                .forEach(txn -> System.out.println(txn.getId() + " | Vehicle: " + txn.getVehicle().getRegNumber() +
                        " | Liters: " + txn.getLitersDelivered() + " | Status: " + txn.getStatus()));
    }

    // =================== HELPERS ===================
    private static FuelType readFuelType() {

        while (true) {
            String input = ConsoleUI.readNonEmpty("Fuel type (PETROL / DIESEL)");
            try { return FuelType.valueOf(input.toUpperCase()); }
            catch (IllegalArgumentException e) { ConsoleUI.error("Invalid type."); }
        }
    }

    private static void setupDefaultUsers() {
        if (userRepo.getAllUsers().isEmpty()) {
            User admin = new User(IdGenerator.generateUserId(), "admin", UserRole.ADMIN);
            userRepo.addUser(admin);
        }
    }
}
