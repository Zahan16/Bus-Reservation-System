package CustomerDir;
import java.io.Console;
import java.io.IOException;
import java.util.ArrayList;
import StackDir.Stack;
import CusPage.ReservHelpers;
import FilesDir.FileHandling;

public class CustomerService {
    private String filePath = "FilesDir\\customers.txt";
    ArrayList<String> customerDetails = new ArrayList<>();
    ReservHelpers reservHelpers;
    FileHandling file = new FileHandling();
    Console console = System.console();
    
    public ReservHelpers getReservHelpers() {
        if (reservHelpers == null) {
            reservHelpers = new ReservHelpers(); // Create only when needed
        }
        return reservHelpers;
    }

    public void createCustomer()
    {
        try {
            System.out.println("====== Create New Customer ======");
            System.out.println("Insert following details to create a customer\n");
            String customerNumber = console.readLine("1. Customer Number: ");
            Boolean fileExist = file.fileExist(filePath);
            if(fileExist) {
                String searchCus = file.searchSingleRecordInFile(filePath, customerNumber, 0);
                if(!(searchCus == null)  || !(searchCus == "File is empty.")) {
                    System.out.println("Customer already exist. Please try again.");
                    return;
                }
            } else {
                file.createFile(filePath);
            }
            customerDetails.add(customerNumber);
            customerDetails.add(console.readLine("2. Name: "));
            customerDetails.add(console.readLine("3. Mobile: "));
            customerDetails.add(console.readLine("4. Email: "));
            customerDetails.add(console.readLine("5. City: "));
            customerDetails.add(console.readLine("6. Age: "));
    
            int count = 0;
            String customerRecord = "";
            for (String data : customerDetails){
                count++;
                customerRecord += data;
                if(customerDetails.size() != count){
                    customerRecord += ",";
                }
            }
    
            customerDetails.clear(); // crear the array list
    
            file.appendToFile(filePath, customerRecord);
            System.out.println("\n" + "Customer added to the file" + "\n");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
          
    }
    
    public String searchCustomerByCusNumber() throws IOException {
        String returnVal;
        do {
            String customerNumber = console.readLine("Insert Customer Number: ");
            returnVal = file.searchSingleRecordInFile(filePath, customerNumber, 0);
            if (returnVal == null) {
                System.out.println("Customer not found. Please try again.");
            }
        }
        while (returnVal == null);
        
        return returnVal;
    }

    public void sortCustomerNewToOld(){
        try {
            Stack customerStack = file.addCustomersToStack(filePath);

            if (customerStack != null)
            while (true) {
                if(customerStack.peek() != "NotFound"){
                    String poppedVal = customerStack.pop();
                    System.out.print("Customer: ");
                    System.out.println(poppedVal.substring(0, 2));
                } else {
                    break;
                }
            } else {
                System.out.println("No customers found.");
            }
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    public void searchAllCustomers(){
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

    public void seeNextCustomer() throws IOException, IllegalArgumentException {
        String busNumber = getReservHelpers().CollectDetails("Bus");
        String queueFilePath = "FilesDir\\queue_" + busNumber + ".txt";

        if (!file.fileExist(queueFilePath)) {
            System.out.println("There is no Queue for the bus: " + busNumber);
            return;
        }

        String searchRecord = file.searchSingleRecordInFile(queueFilePath, busNumber, 1);
        if (searchRecord != null && !searchRecord.equals("")) {
            String customerNumber = searchRecord.split(",")[0];
            System.out.println("Next customer is: " + customerNumber);
        } else {
            System.out.println("No customers found in the queue for the bus: " + busNumber);
        }
    }
}
