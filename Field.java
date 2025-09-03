package FinalProject;
import java.util.Random;

public class Field {

    private int [][] vertices;
    Vehicle[][] vehicles;
    public String name;
    public int x;
    public int y;
    public boolean alive;
    public int lives;
    public String type;
    public Coordinate initialPosition;
    static int quadrantLength;

    //constructor
    public Field (int quadrantLength, int number) {

        //initiating the vehicles array
        vehicles = new Vehicle[4][number];

        //populating the array
        //giving each individual vehicle a unique name   
        //assigning randomized field coordinates
        Random random = new Random();
        for (int i = 0; i < vehicles.length; i++){
            for (int j = 0; j < vehicles[i].length; j++){
                int startX = random.nextInt(2 * quadrantLength + 1) - quadrantLength;
                int startY = random.nextInt(2 * quadrantLength + 1) - quadrantLength;
                switch (i) {
                    case 0: vehicles[i][j] = new Car("CAR " + (j + 1), startX, startY, true, 1, "CAR", new Coordinate(startX, startY)); break;
                    case 1: vehicles[i][j] = new Truck("TRUCK " + (j + 1), startX, startY, true, 1, "TRUCK", new Coordinate(startX, startY)); break;
                    case 2: vehicles[i][j] = new SportsCar("SPORTSCAR " + (j + 1), startX, startY, true, 2, "SPORTSCAR", new Coordinate(startX, startY)); break;
                    case 3: vehicles[i][j] = new Tractor("TRACTOR " + (j + 1), startX, startY, true, 1, "TRACTOR", new Coordinate(startX, startY)); break;
                    default: throw new IllegalArgumentException("Invalid vehicle type");
                }
            }
        }

        if (quadrantLength < 0) {
            throw new IllegalArgumentException("Quadrant length cannot be negative.");
        }

        this.vertices = new int[4][2];

        this.vertices[0][0] = -quadrantLength;
        this.vertices[0][1] = -quadrantLength;

        this.vertices[1][0] = quadrantLength;
        this.vertices[1][1] = -quadrantLength;

        this.vertices[2][0] = quadrantLength;
        this.vertices[2][1] = quadrantLength;

        this.vertices[3][0] = -quadrantLength;
        this.vertices[3][1] = quadrantLength;     
        
    }
    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    // set Number of vehicles 
    public void setVehicles(int number) { 
        if (number < 4) { //basic validation
            throw new IllegalArgumentException("Number of each vehicle type must be > 4"); 
        } else {
        this.vehicles = new Vehicle[4][number]; 
        }
    }

    public void fieldBoundary(int i, int j, int quadrantLength) {
        Vehicle v = vehicles[i][j];
        if (v.getX() < -quadrantLength || v.getX() > quadrantLength ||
        v.getY() < -quadrantLength || v.getY() > quadrantLength) {
        v.setLives(v.getLives() - 1);
        }
    }
}