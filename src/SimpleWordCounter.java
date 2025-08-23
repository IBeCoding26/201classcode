import java.util.*;
import java.io.*;

/**
 * Read a text file, convert all words to lower case, track
 * the unique words and the number of times each occurs.
 * 
 * @author Owen Astrachan
 * @version 1.0 for Compsci 201, Fall 2025
 */


public class SimpleWordCounter {

    public static void main(String[] args) throws FileNotFoundException {

        // counts[k] == # occurrences of words[k], i.e., parallel arrays
        ArrayList<String> words = new ArrayList<>();
        ArrayList<Integer> counts = new ArrayList<>();

        String fname = "data/littlebrother.txt";
        Scanner scan = new Scanner(new File(fname));
        int maxCount = 0;
        while (scan.hasNext()) {
            String s = scan.next().toLowerCase();
            int index = words.indexOf(s);
            if (index == -1) {    // not seen before, first occurrence
                words.add(s);
                counts.add(1);
            }
            else {
                // already found, increment count
                counts.set(index, 
                           counts.get(index) + 1); 
                if (counts.get(index) > maxCount) {
                    maxCount = counts.get(index);
                }
            }
        }
        System.out.printf("maximum # occurrences = %d\n",maxCount);
        int threshold = maxCount/3;
        System.out.printf("words > threshold of %d\n",threshold);
        for(int k=0; k < words.size(); k++) {
            int value = counts.get(k);
            if (value > threshold) {
                System.out.printf("%-10s %5d\n", words.get(k),value);
            }
        }

        scan.close();
    }
}
