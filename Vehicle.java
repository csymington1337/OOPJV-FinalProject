package FinalProject;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Vehicle {
    protected String name;
    protected int x;
    protected int y;
    protected boolean alive;
    protected int lives;
    protected Coordinate currentPosition;
    protected Coordinate newPosition;
    private List<Coordinate> movementHistory = new ArrayList<>();

    //constructor
    public Vehicle (String name, int x, int y, boolean alive, int lives, Coordinate initialPosition) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.alive = true;
        this.lives= lives;
        this.currentPosition = new Coordinate(x, y);
    }

    // return name of Vehicle 
    public String getName() {
        return name;
    } 

    // return X Coordinate 
    public int getX() {
        return x;
    } 

    // return Y Coordinate 
    public int getY() {
        return y;
    } 

    public Coordinate getCurrentPosition() {
        return currentPosition;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void addToHistory(Coordinate c) {
        movementHistory.add(c);
    }

    public List<Coordinate> getMovementHistory() {
        return movementHistory;
    }

    // return alive/dead status 
    public boolean getAlive() {
        return alive;
    } 

    // return Lives 
    public int getLives() {
        return lives;
    }

    // set Lives 
    public void setLives(int lives) { 
        this.lives = lives;
        if (this.lives <= 0) { 
            this.alive = false;
        } 
    }

    public abstract String getType();

    public String toString() {
        return String.format("%nLocated at: %02d,%02d%nVehicle is alive: %b", getX(), getY(), getAlive());
    }

    public void move () {
        if (!alive == true) {
            throw new IllegalStateException("move method invoked on dead vehicle");
        } else {
            Random random = new Random();
            if (random.nextBoolean()) {
                if (random.nextBoolean()) {
                    x++;
                    this.currentPosition = new Coordinate(x, y);
                } else {
                    x--;
                    this.currentPosition = new Coordinate(x, y);
                }
            } else {
                if (random.nextBoolean()) {
                    y++;
                    this.currentPosition = new Coordinate(x, y);
                } else {
                    y--;
                    this.currentPosition = new Coordinate(x, y);
                }
            }
        }

        
    }
}
