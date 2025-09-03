package FinalProject;
import java.util.Random;

public class Tractor extends Vehicle{
    private String type;
    private String vehicleName;

    public Tractor (String vehicleName, int x, int y, boolean alive, int lives, String type, Coordinate initialPosition) {
        super(vehicleName, x, y, alive, 1, initialPosition);        
        this.type = "TRACTOR";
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
        Random random = new Random();
        int selectedOption = random.nextInt(12);
        if (!alive == true) {
            throw new IllegalStateException("move method invoked on dead vehicle");
        } else {
            if (random.nextBoolean()) {
                switch (selectedOption) {
                    case 0:
                        x = x + 3;
                        y = y + 0;
                        this.currentPosition = new Coordinate(x, y);
                        break;
                    case 1:
                        x = x - 3;
                        y = y + 0;
                        this.currentPosition = new Coordinate(x, y);
                        break;
                    case 2:
                        x = x + 2;
                        y = y - 1;
                        this.currentPosition = new Coordinate(x, y);
                        break;
                    case 3:
                        x = x + 2;
                        y = y + 1;
                        this.currentPosition = new Coordinate(x, y);
                        break;
                    case 4:
                        x = x - 2;
                        y = y - 1;
                        this.currentPosition = new Coordinate(x, y);
                        break;
                    case 5:
                        x = x - 2;
                        y = y + 1;
                        this.currentPosition = new Coordinate(x, y);
                        break;
                    case 6:
                        x = x + 1;
                        y = y - 2;
                        this.currentPosition = new Coordinate(x, y);
                        break; 
                    case 7:
                        x = x + 1;
                        y = y + 2;
                        this.currentPosition = new Coordinate(x, y);    
                        break;
                    case 8:
                        x = x - 1;
                        y = y + 2;
                        this.currentPosition = new Coordinate(x, y);
                        break;
                    case 9:
                        x = x - 1;
                        y = y - 2;
                        this.currentPosition = new Coordinate(x, y);
                        break;
                    case 10:
                        x = x + 0;
                        y = y + 3;
                        this.currentPosition = new Coordinate(x, y);
                        break;
                    case 11:
                        x = x + 0;
                        y = y - 3;
                        this.currentPosition = new Coordinate(x, y);
                        break;
                }
            } else {
                x = x + 0;
                y = y + 0;
            }
        }  
    }
}

