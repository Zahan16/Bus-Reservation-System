package AdminPage;

import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;
import BusDir.BusService;
import CustomerDir.CustomerService;
import MainMenuDir.MainMenu;
import CusPage.CusReserv;

public class AdminMenuLogic {

    Scanner scn = new Scanner(System.in);
    BusService busService;
    CustomerService customerService;
    CusReserv cusReserv;
    AdminMenu adminMenu;
    MainMenu mainMenu;
    private int choice;
    private boolean exitProgram;

    private final String YELLOW = "\u001B[33m";
    private final String RESET = "\u001B[0m";

    public AdminMenuLogic() {
        this.busService = new BusService();
        this.customerService = new CustomerService();
        this.adminMenu = new AdminMenu();
        this.mainMenu = new MainMenu();
        this.cusReserv = new CusReserv();
        this.choice = 0;
        this.exitProgram = false;
    }

    public void runMenu() throws IOException, IllegalArgumentException {
        try {
            adminMenu.displayMenu();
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

        try {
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
    }
    
    public void handleUserChoice(int choice){
        try {
            switch (choice) {
                case 1:
                    busService.createBus();
                    break;
                case 2:
                    customerService.createCustomer();
                    break;
                case 3:
                    busService.searchAllBuses();
                    break;
                case 4:
                    System.out.println("\n" + busService.searchBusByRouteNumber());
                    break;
                case 5: 
                    System.out.println(busService.searchBusByStartLocation());
                    break;
                case 6:
                    customerService.sortCustomerNewToOld();
                    break;
                case 7:
                    customerService.searchAllCustomers();
                    break;
                case 8:
                    customerService.seeNextCustomer();
                    break;
                case 9:
                    cusReserv.cancelReservation(null);
                    break;
                case 0:
                    System.out.println("Exiting program...");
                    exitProgram = true;
                    break;
                default:
                    System.out.println(YELLOW + "Invalid Action.." + RESET);
                    break;
            }
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
