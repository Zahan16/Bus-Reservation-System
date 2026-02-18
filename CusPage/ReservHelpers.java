package CusPage;

import FilesDir.FileHandling;
import java.io.Console;
import java.io.IOException;
import java.util.ArrayList;
import QueueDir.QueueMngr;
import QueueDir.QueueServiceImpli;

public class ReservHelpers {

    private FileHandling file;
    Console console;
    QueueMngr queue;
    private CusReserv cusReserv;

    // No-argument constructor
    public ReservHelpers() {
        this.queue = new QueueServiceImpli();
        this.file = new FileHandling();
        this.console = System.console();
    }

    // Parameterized constructor
    public ReservHelpers(CusReserv cusReserv) {
        this();
        this.cusReserv = cusReserv;
    }

    public String cusCheck () throws IllegalArgumentException, IOException {
        String customerNumber;
        String searchCustomer;
        do {
            customerNumber = console.readLine("1. Customer Number: ");
            searchCustomer = file.searchSingleRecordInFile("FilesDir\\customers.txt", customerNumber, 0);

            if (searchCustomer == null)  {
                System.out.println("Customer not found. Please try again.");
            }
        } while (searchCustomer == null);

        return customerNumber;
    }

    public String checkDetail (String filePath, String searchValue, int searchIndex) throws IllegalArgumentException, IOException {
        String searchDetail = null;

        searchDetail = file.searchSingleRecordInFile(filePath, searchValue, searchIndex);
            if (searchDetail == null)  {
                return searchDetail;
            }
        return searchValue;
    }

    public String checkBusReservations(String filePath, String busNumber) throws IllegalArgumentException, IOException {
        int busCapacity = 0; 
        String busRecord;
        String reservationsString;
        String returnVal = null;
        int totalReservations;
         
        try {
            busRecord = file.searchSingleRecordInFile("FilesDir\\buses.txt", busNumber, 0);
            if (busRecord == null) {
                System.err.println("Bus not found. Please try again.");
                returnVal = "error";
                return returnVal;
            } else {
                busCapacity = Integer.parseInt(busRecord.split(",")[2].trim());
                if (busCapacity <= 0) {
                    System.err.println("Bus capacity is invalid. Please try again.");
                    returnVal = "error";
                    return returnVal;
                }
            }
        }
        catch (NumberFormatException e) {
            System.err.println("Error: Invalid busCapacity format.");
            returnVal = "error";
            return returnVal;
        }

        reservationsString = file.searchManyRecordInFile(filePath, busNumber, 1);

        if (reservationsString != null) {
            String[] reservationDetails = reservationsString.split("\\R");
            String[] record = new String[reservationDetails.length];

            for (int i = 0; i < reservationDetails.length; i++) {
                if (reservationDetails[i].length() >= 2) {
                    record[i] = reservationDetails[i].substring(3, 8);
                }
                else {
                    record[i] = "";
                    System.err.println("Warning: Line '" + reservationDetails[i] + "' is too short to extract bus number.");
                    returnVal = "error";
                    return returnVal;
                }           
            }

            totalReservations = record.length;

            if (totalReservations >= busCapacity) { 
                returnVal = "full";
                return returnVal;
            }   
        }
        returnVal = "available";
        return returnVal;
    }

    public boolean checkReservations(String filepath, String searchString) {
        Boolean isFound = false;
        String record = file.searchManyRecordInFile(filepath, searchString.split(",")[0], 0);
        if (record == null) {
            System.out.println("No reservations found for this customer.");
            return isFound;
        } else {
            String[] records = record.split("\\R");
            for (String rec : records) {
                if (rec.contains(searchString)) {
                    isFound = true;
                    break;
                }
            }
        }
        return isFound;
    }

    public String SplitIntoString (ArrayList<String> array) {
        int count = 0;
        String record = "";
        for (String data: array) {
            record += data;
            count++;
            if (array.size() != count) {
                record += ",";
            }
        }
        return record;
    }

    public String[] GetQueue (String filePath, String searchValue) {
        String record = file.searchManyRecordInFile(filePath, searchValue, 1);
        if (record.equals("Not Found Any Records")) {
            return null;
        } else if (record.equals("Error Occured")) {
            return null;
        } else if (record.equals("File does not exists")) {
            return null;
        } else {
            String[] records = record.split("\\R");
            return records;
        }       
    }

    public void AlreadyReserved(String busNumber, String customerNumber, String reservRecord, Boolean queueFileCreated, String reservationsFilePath, String queueFilePath) throws IOException {
        System.out.print("You have already made a reservation for this bus." + "\n" +
        "Do you want to cancel the reservation and request a new seat?");
        do {
            System.out.print("\n" + "Insert (Y/N): ");
            String request = console.readLine();
            if (request.equalsIgnoreCase("Y")) {
                Boolean cancelled = cusReserv.cancelReservation(reservRecord);
                if (cancelled) {
                    if (!queueFileCreated) {
                        String[] queueDetails = GetQueue(queueFilePath, busNumber);
                        if (queueDetails != null) {
                            int queueLen = queueDetails.length;
                            if (!(queueLen <= 0)) {
                                String firstRecord = queueDetails[0];
                                if (firstRecord != null) {
                                    file.appendToFile(reservationsFilePath, firstRecord);
                                    file.deleteRecordFromFile(queueFilePath, firstRecord);
                                    return;
                                }
                            } else {
                                System.err.println("Queue is empty. No record to remove.\n");
                                return;
                            }
                        }
                        return;                       
                    }
                } else {
                    System.out.println("Error occurred while cancelling the reservation.");
                    return;
                }
            } else if (request.equalsIgnoreCase("N")) {
                System.out.println("Reservation not updated.");
                return;
            } else {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        } while (true);
    }

    public void BusIsFull(String reservRecord, String queueFilePath) {
        String newRecord = queue.enqueue(reservRecord);

        if (file.appendToFile(queueFilePath, newRecord)) {
            System.out.println("Bus is full. You have been added to the waiting list.");
        } else {
            System.out.println("Bus is full. \nError occurred while adding to the waiting list.");
        }
        return;
    }

    public String CollectDetails(String type) throws IllegalArgumentException, IOException {
        String returnVal = null;
        String searchVal = null;
        do {
            searchVal = console.readLine(type + " Number: ");

            if (type.equals("Customer")) {
                returnVal = checkDetail("FilesDir\\customers.txt", searchVal, 0);
                if (returnVal == null) {
                    System.out.println("Customer not found. Please try again.");
                }
            } else if (type.equals("Bus")) {
                returnVal = checkDetail("FilesDir\\buses.txt", searchVal, 0);
                if (returnVal == null) {
                    System.out.println("Bus not found. Please try again.");
                }
            }
        } while (returnVal == null);
        return searchVal;
    }
}
