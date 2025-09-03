package FinalProject;
import java.util.Random;

public class SportsCar extends Vehicle{

    private String type;
    private String vehicleName;

    public SportsCar (String vehicleName, int x, int y, boolean alive, int lives, String type, Coordinate initialPosition) {
        super(vehicleName, x, y, alive, 2, initialPosition);        
        this.type = "SPORTSCAR";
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
        return String.format("Vehicle: %s%s%n", getVehicleName(), super.toString(), "%nLives remaining: %d", getLives());
    }

    @Override
    public void move () {
        if (!alive == true) {
            throw new IllegalStateException("move method invoked on dead vehicle");
        } else {
            Random random = new Random();
            int selectedOption = random.nextInt(12);
        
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
        }   
    }
}
