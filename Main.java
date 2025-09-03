package FinalProject;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {    

    public static void main(String[] args) {
        int number = 0;
        int quadrantLength = 0;
        Scanner input = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Enter desired field quadrant length: ");
                quadrantLength = input.nextInt();
                if (quadrantLength > 0) break;
                System.out.println("Invalid input, quadrant length must be a positive integer: ");
            } catch (InputMismatchException e) {
                System.out.println("Exception: InputMismatchException");
                System.out.println("Invalid input. Please enter a number: ");
                input.next();
            }
        }

        while (true) {
            try {
                System.out.print("Enter desired number of each vehicle type (minimum 4): ");
                number = input.nextInt();
                if (number >= 4) break;
                System.out.println("Please enter a number greater than or equal to 4: ");
            } catch (IllegalArgumentException e){
                System.out.println("Invalid input. Please enter an integer value greater than or equal to 4: ");
                input.next();
            } catch (InputMismatchException e){
                System.out.println("Invalid input. Please enter a number: ");
                input.next();
            }
        }
        input.close();

        try {
            Field field = new Field(quadrantLength, number);
            field.setVehicles(number);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("An error has occurred, please restart the program.");
            return;
        }
        
        Simulator newSimulation = new Simulator(quadrantLength, number);
        newSimulation.run();
    }
}
