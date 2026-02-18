package FilesDir;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedList;
import StackDir.Stack;

public class FileHandling {

    public boolean fileExist(String filePath) {
        File file = new File(filePath);
        return file.exists();
    }

    public void createFile(String filePath) {
        File file = new File(filePath);

        try {
            if (file.createNewFile()) {
                System.out.println("File Created " + file.getName());
            } else {
                System.out.println("File already exists");
            }
        } catch (IOException e) {
            System.out.println("Error occured");
            e.printStackTrace();
        }
    }

    public Boolean appendToFile(String filePath, String textToAppend) {
        File file = new File(filePath);

        try {
            // * create FileWriter object in append mode
            FileWriter fileWriter = new FileWriter(file, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            // * Write to text file
            bufferedWriter.write(textToAppend);
            bufferedWriter.newLine();

            // * Close buffer writer
            bufferedWriter.close();
            fileWriter.close();
            return true;
        } catch (IOException e) {
            System.out.println("Error occured " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public String searchSingleRecordInFile(String filePath, String searchValue, int searchIndex) throws IOException, IllegalArgumentException {

        if (filePath == null || searchValue == null) {
            throw new IllegalArgumentException("File path or search value cannot be null.");
        }

        File file = new File(filePath);

        if (!file.exists()) {
            throw new FileNotFoundException("File not found: " + filePath);
        }

        if (file.isDirectory()) {
            throw new IllegalArgumentException("Path is a directory, not a file.");
        }

        if (Files.size(Paths.get(filePath)) == 0) {
            return "File is empty.";
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] record = line.split(",");
                if (searchIndex >= 0 && searchIndex < record.length) {
                    if (record[searchIndex].toLowerCase().equals(searchValue.toLowerCase())) {
                        return line;
                    }
                } else {
                    throw new IllegalArgumentException("Search index is out of bounds.");
                }
            }
        }
        return null; // Return null if no match is found
    }

    public String readFile(String filePath) {
        File file = new File(filePath);
        String returnString = "";

        if (file.exists() && !file.isDirectory()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    returnString += line + "\n";
                }

            } catch (IOException e) {
                System.out.println("Error occured " + e.getMessage());
                e.printStackTrace();
            }
        }
        return returnString;
    }

    public String searchManyRecordInFile(String filePath, String searchValue, int searchIndex){
        String returnString = null;
    
        File file = new File(filePath);

        if(file.exists() && !file.isDirectory()){
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                boolean found = false;
                while((line = br.readLine()) != null){
                    String[] record = line.split(",");
                    if(record[searchIndex].toLowerCase().equals(searchValue.toLowerCase())){
                        returnString = (returnString == null ? "" : returnString) + line + "\n";
                        found = true;
                    }
                }

                if(!found){
                    returnString = "Not Found Any Records";
                }

            } catch (IOException e) {
                System.out.println("Error Occured");
                e.printStackTrace();
            }
        } else {
            System.out.println("File does not exists");
        }
        return returnString;
    }

    public Stack addCustomersToStack(String filePath){
        Stack stack = new Stack();

        File file = new File(filePath);

        if(file.exists() && !file.isDirectory()){
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    stack.push(line);
                }
            } catch (IOException e) {
                System.out.println("Error Occured");
                e.printStackTrace();
            }
        } else {
            System.out.println("File does not exists");
        }

        return stack;
    }

    public LinkedList<String> getCustomerList(String filePath){
        LinkedList<String> list = new LinkedList<>();

        File file = new File(filePath);

        if (file.exists() && !file.isDirectory()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    list.add(line);
                }
            } catch (IOException e) {
                System.out.println("Error Occured");
                e.printStackTrace();
            }
        } else {
            System.out.println("File Not Found");
        }

        return list;
    }

    public Boolean deleteRecordFromFile(String filePath, String recordToDelete) {
        File inputFile = new File(filePath);
        File tempFile = new File(filePath + ".tmp");
        boolean recordFound = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String currentLine;
            String trimmedRecordToDelete = recordToDelete.trim();

            while ((currentLine = reader.readLine()) != null) {
                String trimmedCurrentLine = currentLine.trim();
                if (trimmedCurrentLine.equals(trimmedRecordToDelete)) {
                    recordFound = true;
                    // Don't write the line to the temporary file, effectively deleting it
                } else {
                    writer.write(currentLine);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Error processing file: " + e.getMessage());
            return false;
        }

        // Delete the original file
        if (!inputFile.delete()) {
            System.err.println("Could not delete the original file: " + inputFile.getAbsolutePath());
            // Attempt to delete the temporary file to avoid data corruption
            tempFile.delete();
            return false;
        }

        // Rename the temporary file to the original file's name
        if (!tempFile.renameTo(inputFile)) {
            System.err.println("Could not rename the temporary file: " + tempFile.getAbsolutePath() +
                               " to " + inputFile.getAbsolutePath());
            return false;
        }

        return recordFound;
    }
}
