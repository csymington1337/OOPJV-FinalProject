package FinalProject;

public class Car extends Vehicle {

    private String type;
    private String vehicleName;
    
    public Car (String vehicleName, int x, int y, boolean alive, int lives, String type, Coordinate initialPosition) {
        super(vehicleName, x, y, alive, 1, initialPosition);        
        this.type = "CAR";
        this.vehicleName = vehicleName;
    }

    // return Type 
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
    
}
