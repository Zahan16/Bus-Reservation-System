package MainMenuDir;

public class MainMenu {

    private final static String GREEN = "\u001B[32m";
    private final static String RESET = "\u001B[0m";
    private final static String CYAN = "\u001B[36m";
    private final static String YELLOW = "\u001B[33m";
    private final static String RED = "\u001B[31m";
    
    public void displayMainMenu() {
        try {
            System.out.println();
            System.out.println(GREEN + "==========================================" + RESET);
            System.out.println(CYAN + "#           BUS RESERVATIONS SYS         #" + RESET); 
            System.out.println(GREEN + "==========================================" + RESET);
            System.out.println(YELLOW + "           Select An Option               " + RESET);
            System.out.println(RED + "# 1. Admin Page                          #" + RESET);
            System.out.println(RED + "# 2. Customer Page                       #" + RESET);
            System.out.println(RED + "# 0. Exit                                #" + RESET);
            System.out.println(GREEN + "==========================================" + RESET);
        } catch (Exception e) {
            System.out.println("An error occurred while displaying the menu: " + e.getMessage());
        }
    }
}
