package MainMenuDir;

import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;
import AdminPage.AdminMenuLogic;
import CusPage.CusReservMenuLogic;

public class MainMenuLogic {
    private final static String YELLOW = "\u001B[33m";
    private final static String RESET = "\u001B[0m";

    private MainMenu mainMenu;
    private AdminMenuLogic adminPage;
    private CusReservMenuLogic cusPage;
    private int choice = 0;
    private boolean exitProgram = false;
    Scanner scn = new Scanner(System.in);

    public MainMenuLogic() {
        this.mainMenu = new MainMenu();
        this.adminPage = new AdminMenuLogic();
        this.cusPage = new CusReservMenuLogic();
    }

    public void runProgram() throws IOException, IllegalArgumentException {
        try {
            System.out.println();
            mainMenu.displayMainMenu();
            while (!exitProgram) {
                getUserChoice();
                handleUserChoice(choice);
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
    }

    private void handleUserChoice(int choice) throws IOException, IllegalArgumentException {
        try {
            switch (choice) {
                case 1:
                    adminPage.runMenu();// Logic for Admin Page
                    break;
                case 2:
                    cusPage.runMenu();// Logic for Customer Page
                    break;
                case 0:
                    exitProgram = true;
                    System.out.println("Exiting Program..");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } catch (Exception e) {
            System.out.println("An error occurred while handling user choice: " + e.getMessage());
        }
    }
}
