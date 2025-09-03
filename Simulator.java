package FinalProject;
import java.util.ArrayList;
import java.util.List;

public class Simulator {

    int quadrantLength;
    int number;
    public int x;
    public int y;
    public boolean alive;
    Vehicle[][] arrayInstance;
    public int lives;
    private static List<Coordinate> positionHistory;
    int turnCount = 0;

    public Coordinate getCurrentPosition(Vehicle vehicle) {
    return vehicle.getCurrentPosition();
}

    public Simulator(int quadrantLength, int number) {
        this.quadrantLength = quadrantLength;
        this.number = number;
        Simulator.positionHistory = new ArrayList<>();
    }

    public List<Coordinate> getPositionHistory() {
        return positionHistory;
    }

    //run one turn of the simulation
    public void run() {   
        long startTime = System.currentTimeMillis();

        Field field = new Field(quadrantLength, number);
        Vehicle[][] arrayInstance = field.vehicles;

        boolean anyAlive;
        int turn = 1;
        do {
            System.out.println("Turn " + turn + ": ");
            for (int i = 0; i < arrayInstance.length; i++) {
                for (int j = 0; j < arrayInstance[i].length; j++) {
                    Vehicle v = arrayInstance[i][j];
                    if (v != null) {
                        String status;
                        if (!v.alive) {
                            status = "(DEAD)";
                        } else {
                            status = v.getCurrentPosition() != null ? v.getCurrentPosition().toString() : "(UNKNOWN)";
                        }
                        System.out.print(v.getName() + " " + status);
                        // Print comma except for last vehicle
                        if (!(i == arrayInstance.length - 1 && j == arrayInstance[i].length - 1)) {
                            System.out.print(", ");
                        }
                    }
                }
            }
            System.out.println();

            anyAlive = false;
            for (int i = 0; i < arrayInstance.length; i++) {
                for (int j = 0; j < arrayInstance[i].length; j++) {
                    Vehicle trackedVehicle = arrayInstance[i][j];
                    if (trackedVehicle != null && trackedVehicle.alive) {
                        anyAlive = true;
                        positionHistory.add(trackedVehicle.getCurrentPosition());
                        try {
                            trackedVehicle.move();
                            field.fieldBoundary(i, j, quadrantLength);
                            trackedVehicle.addToHistory(trackedVehicle.getCurrentPosition());
                        } catch (IllegalStateException e) {
                            System.out.println("Exception: IllegalStateException");
                            System.out.printf("He's dead, Jim%nYou can't move a dead vehicle");
                        }
                    } 
                }
            }
            turn++;
        } while (anyAlive);

        long endTime = System.currentTimeMillis();
        System.out.println("Simulation finished. All vehicles are dead.");

        System.out.println("Simulation terminated in " + (turn - 1) + " turns in the field of " + quadrantLength + "*" + quadrantLength);

        printTopVehiclesByType(arrayInstance, "SPORTSCAR", 3);
        printTopVehiclesByType(arrayInstance, "CAR", 3);
        printTopVehiclesByType(arrayInstance, "TRUCK", 3);
        printTopVehiclesByType(arrayInstance, "TRACTOR", 3);

        long elapsedMillis = endTime - startTime;
        double elapsedSeconds = elapsedMillis / 1000.0;

        System.out.println("Simulation took total " + elapsedSeconds + " seconds until all vehicles are terminated.");
    }  

    private void printTopVehiclesByType(Vehicle[][] arrayInstance, String type, int topN) {
        List<Vehicle> vehiclesOfType = new ArrayList<>();
        for (int i = 0; i < arrayInstance.length; i++) {
            for (int j = 0; j < arrayInstance[i].length; j++) {
                Vehicle v = arrayInstance[i][j];
                if (v != null && v.getType().equals(type)) {
                    vehiclesOfType.add(v);
                }
            }
        }

        // Sort by movement history size (descending)
        vehiclesOfType.sort((a, b) -> b.getMovementHistory().size() - a.getMovementHistory().size());

        System.out.println("Top " + topN + " " + type + "S:");
        for (int i = 0; i < Math.min(topN, vehiclesOfType.size()); i++) {
            Vehicle v = vehiclesOfType.get(i);
            System.out.print((i + 1) + ". " + v.getName() + " survived " + v.getMovementHistory().size() + " turns: ");
            for (int j = 0; j < v.getMovementHistory().size(); j++) {
                System.out.print(v.getMovementHistory().get(j));
                if (j < v.getMovementHistory().size() - 1) {
                    System.out.print(" -> ");
                }
            }
            System.out.println();
        }
    }
}
