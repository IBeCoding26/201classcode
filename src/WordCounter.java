import java.io.*;
import java.util.*;

/**
 * Written by Claude/Anthropic on 8/17/25
 */
public class WordCounter {
    public static void main(String[] args) {
        String fileName = "sample.txt";  // Name of the file to read
        
        try {
            // Read the file
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            
            Set<String> uniqueWords = new HashSet<>();
            int totalWords = 0;
            String line;
            
            // Read each line from the file
            while ((line = reader.readLine()) != null) {
                // Split the line into words (using whitespace as delimiter)
                String[] words = line.trim().split("\\s+");
                
                // Process each word
                for (String word : words) {
                    if (!word.isEmpty()) {
                        // Convert to lowercase for case-insensitive counting
                        String cleanWord = word.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
                        if (!cleanWord.isEmpty()) {
                            uniqueWords.add(cleanWord);
                            totalWords++;
                        }
                    }
                }
            }
            
            reader.close();
            
            // Print results
            System.out.println("Total number of words: " + totalWords);
            System.out.println("Number of unique words: " + uniqueWords.size());
            
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}