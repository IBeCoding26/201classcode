import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

// written by ChatGPT 5 on 8/17/25

public class WordCount {
    public static void main(String[] args) throws FileNotFoundException {
        // Name of the file to read
        String filename = "input.txt";  // change to your file name

        // Data structures for counting
        int totalWords = 0;
        Set<String> uniqueWords = new HashSet<>();

        // Open file and read words
        Scanner scanner = new Scanner(new File(filename));
        while (scanner.hasNext()) {
            String word = scanner.next();
            totalWords++;
            uniqueWords.add(word);
        }
        scanner.close();

        // Print results
        System.out.println("Total words read: " + totalWords);
        System.out.println("Unique words read: " + uniqueWords.size());
    }
}
