import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ChatGPTCountWords {
    public static void main(String[] args) {
        // Name of the file to read
        String fileName = "data/kjv10.txt";
        
        // Initialize variables to keep track of total and unique words
        int totalWords = 0;
        Set<String> uniqueWords = new HashSet<>();
        
        // Read the file
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Split the line into words
                String[] words = line.split("\\s+");
                
                // Update the total word count
                totalWords += words.length;
                
                // Add words to the set of unique words
                for (String word : words) {
                    uniqueWords.add(word);
                }
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
        
        // Print the results
        System.out.println("Total number of words read: " + totalWords);
        System.out.println("Number of unique words read: " + uniqueWords.size());
    }
}

