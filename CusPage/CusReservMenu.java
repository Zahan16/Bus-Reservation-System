package CusPage;

public class CusReservMenu {
    
    private final static String GREEN = "\u001B[32m";
    private final static String RESET = "\u001B[0m";
    private final static String CYAN = "\u001B[36m";
    private final static String YELLOW = "\u001B[33m";

    public void displayMenu() {
        System.out.println(GREEN + "==========================================" + RESET);
        System.out.println(CYAN + "#              CUSTOMER MENU             #" + RESET); 
        System.out.println(GREEN + "==========================================" + RESET);
        System.out.println(YELLOW + "           Select An Option               " + RESET);
        System.out.println("# 1. Show Bus Schedules               #");
        System.out.println("# 2. Search Bus by route number       #");
        System.out.println("# 3. Search Bus by start location     #");
        System.out.println("# 4. Make a Reservation               #");
        System.out.println("# 5. View Reservations                #");
        System.out.println("# 6. Cancel a Reservation             #");
        System.out.println("# 0. Exit program                     #");
        System.out.println(GREEN + "==========================================" + RESET);
    }

}
