package CusPage;

import BusDir.BusService;
import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;
import MainMenuDir.MainMenu;

public class CusReservMenuLogic {

    BusService busService;
    CusReserv cusReserv;
    CusReservMenu cusReservMenu;
    Boolean exitProgram = false;
    MainMenu mainMenu = new MainMenu();
    int choice = 0;
    Scanner scn;

    private final static String RESET = "\u001B[0m";
    private final static String YELLOW = "\u001B[33m";

    public CusReservMenuLogic() {
        busService = new BusService();
        cusReserv = new CusReserv();
        cusReservMenu = new CusReservMenu();
        scn = new Scanner(System.in);
    }

    public void runMenu() throws IOException, IllegalArgumentException {
        try {
            cusReservMenu.displayMenu();
            exitProgram = false;
            while (!exitProgram) {
                getUserChoice();
                handleUserChoice(choice);
            }
            if (exitProgram) {
                mainMenu.displayMainMenu();
            }
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    private int getUserChoice() {
        try{
            System.out.print(YELLOW + "Select your input >> " + RESET);

            if (scn.hasNextInt()) {
                choice = scn.nextInt();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scn.next(); // Clear the invalid input
                return getUserChoice(); // Retry getting user choice
            }
        } catch (NoSuchElementException e) {
            System.out.println("No input available. Exiting program...");
            exitProgram = true;
        }
        return choice;
    };

    private void handleUserChoice(int choice) throws IOException, IllegalArgumentException {
        try {
            switch (choice) {
                case 1:
                    busService.searchAllBuses();
                    break;
                case 2:
                    System.out.println(busService.searchBusByRouteNumber());
                    break;
                case 3:
                    System.out.println(busService.searchBusByStartLocation());
                    break;
                case 4:
                    cusReserv.makeReservation();
                    break;
                case 5:
                    cusReserv.viewReservations();
                    break;
                case 6:
                    cusReserv.cancelReservation(null);
                    break;
                case 0:
                    exitProgram = true;
                    System.out.println("Exiting program..");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }    
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
