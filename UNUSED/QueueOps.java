//package UNUSED;
// package Obsolete;

// import java.util.NoSuchElementException;
// import java.util.Scanner;

// import BusDir.BusService;
// import CustomerDir.CustomerService;
// import java.io.IOException;
// import FilesDir.FileHandling;
// import QueueDir.Queue;
// import AdminPage.AdminMenu;

// public class QueueOps {
//     final String ANSI_GREEN = "\u001B[32m";
//     final String ANSI_YELLOW = "\u001B[33m";
//     final String ANSI_RESET = "\u001B[0m";

//     Queue newQueue;
//     CustomerService customerService;
//     BusService busService;
//     FileHandling file;
//     QueueOpsMenu queueOpsMenu;
//     AdminMenu adminMenu;
//     private int choice = 0;
//     private boolean exitProgram = false;
//     Scanner scn = new Scanner(System.in);

//     public QueueOps(CustomerService customerService, BusService busService) {
//         this.customerService = customerService;
//         this.busService = busService;
//         this.file = new FileHandling();
//         this.queueOpsMenu = new QueueOpsMenu();
//         this.adminMenu = new AdminMenu();
//     }

//     public void runProgram() {
//         queueOpsMenu.displayMenu();
//         exitProgram = false;
//         while (!exitProgram) {
//             getUserChoice();
//             handleUserChoice(choice);
//         }
//         if (exitProgram) {
//             adminMenu.displayMenu();
//          }
//     }

//     private int getUserChoice() {
//         try {
//             System.out.print(ANSI_YELLOW + "Select your input >> " + ANSI_RESET);

//             if (scn.hasNextInt()) {
//                 choice = scn.nextInt();
//             } else {
//                 System.out.println("Invalid input. Please enter a number.");
//                 scn.next(); // Clear the invalid input
//                 return getUserChoice(); // Retry getting user choice
//             }
//         } catch (NoSuchElementException e) {
//             System.out.println("No input available. Exiting program...");
//             exitProgram = true;
//         }
//         return choice;
//     }

//     public void handleUserChoice(int choice) {
            
//         switch (choice) {
//             case 1:
//                 if (newQueue == null) {
//                     System.out.println("Queue is not created");
//                 } else if (newQueue.isEmpty()) {
//                     System.out.println("Queue is empty");
//                 } else {
//                     System.out.println("Queue is not empty");
//                 }
//                 break;
//             case 2:
//                 if (newQueue == null) {
//                     System.out.println("Queue is not created. Please create the queue first.");
//                     break;
//                 }
        
//                 String value = null;
//                 try {
//                     value = customerService.searchCustomerByCusNumber();
//                 } 
//                 catch (IOException e) {
//                     System.out.println("Error: " + e.getMessage());
//                 }
        
//                 if (value != null && !value.isEmpty()) {
//                     synchronized (this) {
//                         newQueue.enqueue(value);
//                     }
//                     String customerNumber = value.substring(0, 2);
//                     System.out.println(ANSI_GREEN + "Customer " + customerNumber + " added to queue." + ANSI_RESET);
//                 }
//                 break;
//             case 3:
//                 synchronized (this) {
//                     if (newQueue == null) {
//                         System.out.println("Queue is not created. Please create the queue first.");
//                         break;
//                     }
        
//                     if (!newQueue.isEmpty()) {
//                         String removedValue = newQueue.dequeue();
//                         String customerNumber = removedValue.substring(0, 2);
//                         System.out.println(ANSI_GREEN + "Customer " + customerNumber + " removed from queue." + ANSI_RESET);
//                     } else {
//                         System.out.println(ANSI_GREEN + "Queue is empty" + ANSI_RESET);
//                     }
//                 }
//                 break;
//             case 4:
//                 synchronized (this) {
//                     if (newQueue == null) {
//                         System.out.println("Queue is not created. Please create the queue first.");
//                         break;
//                     }
        
//                     if (!newQueue.isEmpty()) {
//                         String peekedValue = newQueue.peek();
//                         String customerNumber = peekedValue.substring(0, 2);
//                         System.out.println(ANSI_GREEN + "Next customer is: " + customerNumber + ANSI_RESET);
//                     } else {
//                         System.out.println(ANSI_GREEN + "Queue is empty." + ANSI_RESET);
//                     }
//                 }
//                 break;
//             case 5:
//                 if (this.newQueue == null)
//                     System.out.println("Queue is not created");
//                 else 
//                     newQueue.deleteQueue();
//                     newQueue = null;
//                     System.out.println("Queue deleted.");
//                 break;
//             case 6:
//                 if (this.newQueue == null){
//                     System.out.println("Queue is not created");
//                 }
//                 else if (this.newQueue.isEmpty()){
//                     System.out.println("Queue is empty");
//                 }
//                 else
//                     newQueue.display();
//                 break;
//             case 0:
//                 exitProgram = true;
//                 System.out.println("Exiting program...");
//                 break;
//             default:
//                 System.out.println("Invalid choice. Please try again.");

//         }
//     }
// }