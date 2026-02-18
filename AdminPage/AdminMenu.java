package AdminPage;

public class AdminMenu {
    
    private final static String GREEN = "\u001B[32m";
    private final static String RESET = "\u001B[0m";
    private final static String CYAN = "\u001B[36m";
    private final static String YELLOW = "\u001B[33m";
    
    public void displayMenu(){
        System.out.println(YELLOW + "================================================" + RESET);
        System.out.println(GREEN + "#                ADMIN MENU                    #" + RESET);
        System.out.println(YELLOW + "================================================" + RESET);
        System.out.println(CYAN + "# Press 1 to Create New Bus                     #" + RESET);
        System.out.println(CYAN + "# Press 2 to Create New Customer                #" + RESET);
        System.out.println(CYAN + "# Press 3 to Show All Buses                     #" + RESET);
        System.out.println(CYAN + "# Press 4 to Search Bus by Route Number         #" + RESET);
        System.out.println(CYAN + "# Press 5 to Search Bus by Start Location       #" + RESET);
        System.out.println(CYAN + "# Press 6 to Sort Customers new to Old          #" + RESET);
        System.out.println(CYAN + "# Press 7 to Show All Customers                 #" + RESET);
        System.out.println(CYAN + "# Press 8 to See the next Customer in queue     #" + RESET);
        System.out.println(CYAN + "# Press 9 to Cancel a reservation               #" + RESET);
        System.out.println(CYAN + "# Press 0 to Exit                               #" + RESET);
        System.out.println("#                                              #");
        System.out.println(YELLOW + "================================================" + RESET);

    }
}
