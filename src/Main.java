import controlcenters.ControlCenter;
import java.util.List;
import stations.Station;
import users.User;
import vehicles.Vehicle;
import vehicles.vehiclestates.BrokenState;
import vehicles.vehiclestates.StolenState;

public class Main {

    static {
        try {
            // Load vehicle classes
            Class.forName("vehicles.ClassicBike");
            Class.forName("vehicles.ElectricalBike");
            // Load decorator classes
            Class.forName("vehicles.bikeequipments.Basket");
            Class.forName("vehicles.bikeequipments.CarryLuggage");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private static final int NB_STATIONS = 5;
    private static final int NB_VEHICLES = 20;
    private static final int NB_USERS = 10;
    private static final int NB_ROUNDS = 30;

    public static void main(String[] args) {
        ControlCenter controlCenter = ControlCenter.getInstance();

        // initialisation
        controlCenter.init(NB_STATIONS, NB_VEHICLES, NB_USERS);

        System.out.println("\n" + "═".repeat(70));
        System.out.println("  🚲 BIKE SHARING SIMULATION");
        System.out.println("  Configuration: " + NB_STATIONS + " stations | " + NB_VEHICLES + " vehicles | " + NB_USERS + " users | " + NB_ROUNDS + " rounds");
        System.out.println("═".repeat(70) + "\n");
        
        System.out.println("Initial state:");
        printState(controlCenter);

        // simulation de rounds
        for (int round = 1; round <= NB_ROUNDS; round++) {
            System.out.println("\n" + "─".repeat(70));
            System.out.println("Round " + round + " / " + NB_ROUNDS);
            System.out.println("─".repeat(70));
            controlCenter.playOneRound();
            System.out.println("");
            printState(controlCenter);
        }

        System.out.println("\n" + "═".repeat(70));
        System.out.println("  ✅ Simulation completed");
        System.out.println("═".repeat(70));
    }

    private static void printState(ControlCenter controlCenter) {
        List<Station> stations = controlCenter.getStations();
        List<Vehicle> allVehicles = controlCenter.getRecentVehicles();
        int nbVehicles = allVehicles.size();
        for (Vehicle vehicle : allVehicles) {
            if (vehicle.getState() instanceof StolenState) nbVehicles--;
        }
        List<User> users = controlCenter.getUsers();

        System.out.println("Stations:");
        for (Station station : stations) {
            int brokenCount = 0;
            for (Vehicle v : station.getSlots()) {
                if (v != null && v.getState() instanceof BrokenState) brokenCount++;
            }
            String indicator;
            if (station.getNbUsedSlots() == 0) {
                indicator = "🚫 EMPTY";
            } else if (station.getNbUsedSlots() == station.getCapacity()) {
                indicator = "🔴 FULL ";
            } else {
                indicator = "🟢      ";
            }
            String brokenInfo = brokenCount > 0 ? " (" + brokenCount + " 🔧)" : "";
            System.out.println("  " + indicator + " Station " + station.getId() + ": " + 
                             station.getNbUsedSlots() + " / " + station.getCapacity() + " vehicles" + brokenInfo);
        }

        long usersRenting = users.stream().filter(u -> u.getCurrentVehicle() != null).count();
        System.out.println("\n📊 Stats: " + nbVehicles + " vehicles total  |  " + 
                         usersRenting + " users renting  |  " +
                         controlCenter.getBrokenVehicles().size() + " awaiting repair");
    }
}