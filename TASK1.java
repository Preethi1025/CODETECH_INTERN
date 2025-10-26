import java.io.*;
import java.util.Scanner;

public class TASK1 {

    public static void writeToFile(String fileName, String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(content);
            writer.newLine();
            System.out.println("✅ Successfully written to the file.");
        } catch (IOException e) {
            System.out.println("❌ Error writing to file: " + e.getMessage());
        }
    }

    // Method to read and display file content
    public static void readFile(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("\n📖 File Content:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("❌ File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("❌ Error reading file: " + e.getMessage());
        }
    }

    // Method to modify a specific word in the file
    public static void modifyFile(String fileName, String oldWord, String newWord) {
        File file = new File(fileName);
        StringBuilder fileContent = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                fileContent.append(line.replaceAll(oldWord, newWord)).append(System.lineSeparator());
            }
        } catch (IOException e) {
            System.out.println("❌ Error reading file: " + e.getMessage());
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(fileContent.toString());
            System.out.println("✅ File modified successfully. '" + oldWord + "' replaced with '" + newWord + "'");
        } catch (IOException e) {
            System.out.println("❌ Error writing modified file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "sample.txt"; // You can change or create this file in your project folder

        System.out.println("=== FILE HANDLING UTILITY ===");
        System.out.println("1. Write to File");
        System.out.println("2. Read File");
        System.out.println("3. Modify File Content");
        System.out.print("Choose an option (1-3): ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        switch (choice) {
            case 1:
                System.out.print("Enter content to write: ");
                String content = sc.nextLine();
                writeToFile(fileName, content);
                break;

            case 2:
                readFile(fileName);
                break;

            case 3:
                System.out.print("Enter the word to replace: ");
                String oldWord = sc.nextLine();
                System.out.print("Enter the new word: ");
                String newWord = sc.nextLine();
                modifyFile(fileName, oldWord, newWord);
                break;

            default:
                System.out.println("❌ Invalid choice! Please select between 1–3.");
        }

        sc.close();
    }
}
