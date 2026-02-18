package CusPage;

import java.util.ArrayList;
import java.io.Console;
import java.io.IOException;

import FilesDir.FileHandling;

public class CusReserv {

    private FileHandling file;
    Console console;
    private ReservHelpers reservHelpers;
    private String customerNumber;
    private String busNumber;
    private String busReservations;
    private Boolean cusAlreadyReserved;
    private String reservRecord;
    private Boolean reservationsFile;
    private String searchRecord;
    private Boolean cancelRecord;
    private static final String RESERVATIONS_FILE = "FilesDir\\cusReservations.txt";
    private String queueFilePath;
    private String deleteFile;
    Boolean queueFileExist;
    private ArrayList<String> reservDetails;

    public CusReserv() {
        this.file = new FileHandling();
        this.reservDetails = new ArrayList<>();
        this.customerNumber = null;
        this.busNumber = null;
        this.busReservations = null;
        this.cusAlreadyReserved = false;
        this.reservRecord = null;
        this.reservationsFile = false;
        this.queueFilePath = null;
        this.searchRecord = null;
        this.cancelRecord = false;
        this.queueFileExist = false;
        this.deleteFile = null;
        this.console = System.console();
    }

    public ReservHelpers getReservHelpers() {
        if (reservHelpers == null) {
            reservHelpers = new ReservHelpers(this); // Create only when needed
        }
        return reservHelpers;
    }
    
    public void makeReservation() throws IOException, IllegalArgumentException {
        try {
            System.out.println("============= Make a Reservation =============");
            System.out.println("Insert following details to make a reservation\n");
    
            customerNumber = getReservHelpers().CollectDetails("Customer");
            reservDetails.add(customerNumber);
            busNumber = getReservHelpers().CollectDetails("Bus");
            reservDetails.add(busNumber);
    
            System.out.println();
    
            reservRecord = getReservHelpers().SplitIntoString(reservDetails);
            reservationsFile = file.fileExist(RESERVATIONS_FILE);
            Boolean queueFileCreated = false;
            cusAlreadyReserved = getReservHelpers().checkReservations(RESERVATIONS_FILE, reservRecord);
            queueFilePath = "FilesDir\\queue_" + busNumber + ".txt";
    
            if (!file.fileExist(queueFilePath)) {
                file.createFile(queueFilePath);
                queueFileCreated = true;
            }
            
            if (reservationsFile) {
                busReservations = getReservHelpers().checkBusReservations(RESERVATIONS_FILE, reservDetails.get(1)); 
                
                if (busReservations.equals("error")) {
                    System.out.println("Cannot obtain Bus status.");
                    return;
                } 
                
                if (cusAlreadyReserved) {
                    getReservHelpers().AlreadyReserved(busNumber, customerNumber, reservRecord, queueFileCreated, RESERVATIONS_FILE, queueFilePath);
                } 
                
                if (busReservations.equals("full")) {
                    getReservHelpers().BusIsFull(reservRecord, queueFilePath);
                    reservDetails.clear();
                    return;
                }
    
            } else {
                file.createFile(RESERVATIONS_FILE);
            }     
     
            reservDetails.clear();
        
            file.appendToFile(RESERVATIONS_FILE, reservRecord);
            System.out.println("New reservation made successfully!\n");
            return;
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
    

    public void viewReservations() throws IOException, IllegalArgumentException {
        try {
            customerNumber = getReservHelpers().CollectDetails("Customer");
    
            String reservations = file.searchManyRecordInFile(RESERVATIONS_FILE, customerNumber, 0);
            if (reservations == "Not Found Any Records") {
                System.out.println("No reservations found for this customer.");
                return;
            }
            else {
                System.out.println(reservations);
            }
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    public Boolean cancelReservation(String record) throws IOException, IllegalArgumentException {
        try {
            if (record == null) {
                customerNumber = getReservHelpers().CollectDetails("Customer");
                busNumber = getReservHelpers().CollectDetails("Bus");
            } else {
                customerNumber = record.split(",")[0];
                busNumber = record.split(",")[1];
            } 
    
            if (customerNumber != null && busNumber != null) {
                searchRecord = file.searchManyRecordInFile(RESERVATIONS_FILE, customerNumber, 0);
                deleteFile = RESERVATIONS_FILE;

                if (searchRecord == "Not Found Any Records") {
                    queueFilePath = "FilesDir\\queue_" + busNumber + ".txt";
                    queueFileExist = file.fileExist(queueFilePath);

                    if (queueFileExist) {
                        searchRecord = file.searchSingleRecordInFile(queueFilePath, customerNumber, 0);
                        if (searchRecord == null) {
                            System.out.println("No reservations found for this customer.");
                            return false;
                        }
                        deleteFile = queueFilePath;
                    } else {
                        System.out.println("No reservations found for this customer.");
                        return false;
                    }
                } else {   
                    for (int i = 0; i < searchRecord.length(); i++) {
                        String searchVal = searchRecord.substring(3, 8);
    
                        if (searchVal.equals(busNumber)) {
                            searchRecord = searchRecord.split("\\R")[i];
                            break;
                        }
                        else if (i == searchRecord.length() - 1) {
                            if (queueFileExist) {
                                searchRecord = file.searchSingleRecordInFile(queueFilePath, customerNumber, 0);
                                if (searchRecord == null) {
                                    System.out.println("No reservations found for this customer relating to the specified bus.");
                                    return false;
                                }
                                deleteFile = queueFilePath;
                            } else {
                                System.out.println("No reservations found for this customer relating to the specified bus.");
                                return false;
                            }
                        }
                    }
                }
                cancelRecord = file.deleteRecordFromFile(deleteFile, searchRecord);
                if (cancelRecord != false) {
                    System.out.println("Reservation cancelled successfully!");
                    return true;
                } else {
                    System.out.println("Error occurred while cancelling the reservation.\n");
                    return false;
                }
            } else {
                System.out.println("Cannot find the Customer or the Bus.");
                return false;
            }
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
            return false;
        }
    }
}
