package BusDir;

import java.io.Console;
import java.util.ArrayList;
import java.io.IOException;

import FilesDir.FileHandling;

public class BusService {
    private String routeNumber;
    private String filePath = "FilesDir\\buses.txt";
    ArrayList<String> busDetails = new ArrayList<>();

    FileHandling file = new FileHandling();
    Console console = System.console();

    public void createBus(){
        try {
            System.out.println("====== Create New Bus ======");
            System.out.println("Insert following details\n");
            String busNumber = console.readLine("1. Bus Number: ");
            Boolean fileExist = file.fileExist(filePath);
            if(fileExist) {
                String searchBus = file.searchSingleRecordInFile(filePath, busNumber, 0);
                if(!(searchBus == null)  || !(searchBus == "File is empty.")) {
                    System.out.println("Bus already exist. Please try again.");
                    return;
                }
            } else {
                file.createFile(filePath);
            }
            busDetails.add(busNumber);
            busDetails.add(console.readLine("2. Route Number: "));
            busDetails.add(console.readLine("3. Seat Count: "));
            busDetails.add(console.readLine("4. Start Location: "));
            busDetails.add(console.readLine("5. Destination: "));
            busDetails.add(console.readLine("6. Start Time: "));
            busDetails.add(console.readLine("7. Fare: "));
    
            String busRecord = "";
            int count = 0;
            for(String data : busDetails) {
                count++;
                busRecord += data;
                if(busDetails.size() != count){
                    busRecord += ",";
                }
            }
    
            busDetails.clear();
    
            if(file.appendToFile(filePath, busRecord)) {
                System.out.println("\n" + "Bus added to records..!" + "\n");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public String searchBusByBusNumber() throws IOException {
        String record = null;
        try {
            routeNumber = console.readLine("Insert Bus Number to Search: ");
            record = file.searchSingleRecordInFile(filePath, routeNumber, 0);    
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        return record; 
    }

    public void searchAllBuses(){
        try {
            String records = file.readFile(filePath);
            if(!(records.equals(""))) {
                System.out.println(records);
            } else {
                System.out.println("No records found.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public String searchBusByRouteNumber(){
        String record = null;
        try {
            routeNumber = console.readLine("Insert Route Number to Search: ");
            record = file.searchManyRecordInFile(filePath, routeNumber, 1);    
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        return record;      
    }

    public String searchBusByStartLocation(){
        String record = null;
        try {
            String location = console.readLine("Insert Start Location to Search: ");
            record = file.searchManyRecordInFile(filePath, location, 3);    
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        return record;  
    }

}
