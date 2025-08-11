import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * FileHandler - A utility class for file operations
 * 
 * This class provides methods to:
 * - Read text files
 * - Write to text files
 * - Append to existing files
 * - Modify specific lines in files
 * - Display file content
 */
public class FileHandler {
    
    /**
     * Reads a text file and returns its content as a List of Strings
     * 
     * @param filePath Path to the text file
     * @return List of lines from the file
     * @throws IOException If an I/O error occurs
     */
    public static List<String> readFile(String filePath) throws IOException {
        return Files.readAllLines(Paths.get(filePath));
    }
    
    /**
     * Writes content to a text file (overwrites existing content)
     * 
     * @param filePath Path to the text file
     * @param content List of Strings to write to the file
     * @throws IOException If an I/O error occurs
     */
    public static void writeFile(String filePath, List<String> content) throws IOException {
        Files.write(Paths.get(filePath), content);
    }
    
    /**
     * Appends content to an existing text file
     * 
     * @param filePath Path to the text file
     * @param content List of Strings to append to the file
     * @throws IOException If an I/O error occurs
     */
    public static void appendToFile(String filePath, List<String> content) throws IOException {
        Files.write(Paths.get(filePath), content, StandardOpenOption.APPEND);
    }
    
    /**
     * Modifies a specific line in a text file
     * 
     * @param filePath Path to the text file
     * @param lineNumber Line number to modify (1-based index)
     * @param newContent New content for the specified line
     * @throws IOException If an I/O error occurs
     * @throws IndexOutOfBoundsException If line number is invalid
     */
    public static void modifyLine(String filePath, int lineNumber, String newContent) 
            throws IOException, IndexOutOfBoundsException {
        List<String> lines = readFile(filePath);
        
        if (lineNumber < 1 || lineNumber > lines.size()) {
            throw new IndexOutOfBoundsException("Invalid line number");
        }
        
        lines.set(lineNumber - 1, newContent);
        writeFile(filePath, lines);
    }
    
    /**
     * Displays the content of a text file to the console
     * 
     * @param filePath Path to the text file
     * @throws IOException If an I/O error occurs
     */
    public static void displayFile(String filePath) throws IOException {
        List<String> lines = readFile(filePath);
        System.out.println("\nContent of " + filePath + ":");
        System.out.println("----------------------------------");
        for (int i = 0; i < lines.size(); i++) {
            System.out.println((i + 1) + ": " + lines.get(i));
        }
        System.out.println("----------------------------------");
    }
    
    /**
     * Main method to demonstrate file operations
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String filePath = "sample.txt";
        
        try {
            // Create a sample file if it doesn't exist
            if (!Files.exists(Paths.get(filePath))) {
                List<String> initialContent = Arrays.asList(
                    "This is line 1",
                    "This is line 2",
                    "This is line 3"
                );
                writeFile(filePath, initialContent);
                System.out.println("Created new file: " + filePath);
            }
            
            // Display initial content
            displayFile(filePath);
            
            // Demonstrate appending to file
            System.out.println("\nEnter text to append (type 'done' to finish):");
            List<String> newLines = new ArrayList<>();
            while (true) {
                String input = scanner.nextLine();
                if (input.equalsIgnoreCase("done")) break;
                newLines.add(input);
            }
            
            if (!newLines.isEmpty()) {
                appendToFile(filePath, newLines);
                System.out.println("Content appended successfully.");
                displayFile(filePath);
            }
            
            // Demonstrate modifying a line
            System.out.println("\nEnter line number to modify (0 to skip):");
            int lineNumber = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            if (lineNumber > 0) {
                System.out.println("Enter new content for line " + lineNumber + ":");
                String newContent = scanner.nextLine();
                modifyLine(filePath, lineNumber, newContent);
                System.out.println("Line modified successfully.");
                displayFile(filePath);
            }
            
            System.out.println("\nFile operations completed successfully.");
            
        } catch (IOException e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        } catch (IndexOutOfBoundsException e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
