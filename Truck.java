package FinalProject;

import java.util.Random;

public class Truck extends Vehicle{

    private String type;
    private String vehicleName;

    public Truck (String vehicleName, int x, int y, boolean alive, int lives, String type, Coordinate initialPosition) {
        super(vehicleName, x, y, alive, 1, initialPosition);        
        this.type = "TRUCK";
        this.vehicleName = vehicleName;
    }

    @Override
    public String getType() {
        return type;
    }

    // return vehicleName 
    public String getVehicleName() {
        return vehicleName;
    }

    @Override
    public String toString() {
        return String.format("Vehicle: %s%s%n", getVehicleName(), super.toString());
    }

    @Override
    public void move () {
        if (!alive == true) {
            throw new IllegalStateException("move method invoked on dead vehicle");
        } else {
            Random random = new Random();
            if (random.nextBoolean()) {
                if (random.nextBoolean()) {
                    if (random.nextBoolean()) {
                        x = x + 2;
                        this.currentPosition = new Coordinate(x, y);
                    } else {
                        x = x - 2;
                        this.currentPosition = new Coordinate(x, y);
                    }
                } else {
                    if (random.nextBoolean()) {
                        y = y + 2;
                        this.currentPosition = new Coordinate(x, y);
                    } else {
                        y = y - 2;
                        this.currentPosition = new Coordinate(x, y);
                    }
                }
            } else {
                if (random.nextBoolean()) {
                    x = x + 2;
                    y = y + 2;
                    this.currentPosition = new Coordinate(x, y);
                } else {
                    x = x - 2;
                    y = y - 2;
                    this.currentPosition = new Coordinate(x, y);
                }
            }
        }
    }
}
