import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ChatGPTCountWordsII {
    public static void main(String[] args) throws IOException {
        // Name of the file to read
        String fileName = "data/kjv10.txt";
        int totalWords = 0;
        Set<String> uniqueWords = new HashSet<>();
        Scanner scanner = new Scanner(new File(fileName));
        
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] words = line.split("\\s+");
            totalWords += words.length;

            for (String word : words) {
                uniqueWords.add(word);
            }
        }
        scanner.close();

        System.out.println("Total number of words read: " + totalWords);
        System.out.println("Number of unique words read: " + uniqueWords.size());
    }
}
