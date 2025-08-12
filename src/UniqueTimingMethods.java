import java.io.*;
import java.util.*;
import java.util.function.Function;

/**
 * Illustrate three different ways to determine how many unique words
 * are in a list of words (read from a text file). This provides
 * a way to compare/analyze trade-offs in algorithmic approaches
 * 
 * Use of Function objects to pass a method/function as a parameter, each
 * of the xyzUnique methods accepts a list of Strings and returns the number
 * of unique strings in the list
 * 
 * @author Owen Astrachan
 * @version 1.0 for Compsci 201, Fall 2025
 */

public class UniqueTimingMethods {

    /**
     * Return a list of words read from a file
     * @param filename is name of (accessible) file to read from
     * @return ArrayList of the space-delimited words read (using a Scanner and .next)
     * @throws FileNotFoundException if reading fails
     */
    public static ArrayList<String> readWords(String filename) throws FileNotFoundException{
        ArrayList<String> words = new ArrayList<>();
        Scanner scan = new Scanner(new File(filename));
        while (scan.hasNext()) {
            String s = scan.next().toLowerCase();
            words.add(s);
        }
        scan.close();
        return words;
    }

    /**
     * Calculate (and return) the number of unique Strings in words
     * by adding them all to a HashSet
     * @param words is a list of strings
     * @return number of unique values in words
     */
    public static int setUnique(ArrayList<String> words){
        HashSet<String> set = new HashSet<>();
        set.addAll(words);
        return set.size();
    }
    
    /**
     * Calculate (and return) the number of unique Strings in words
     * by adding unique words to an ArrayList, using .contains to avoid adding duplicates
     * @param words is a list of strings
     * @return number of unique values in words
     */
    public static int listUnique(ArrayList<String> words){
        ArrayList<String> list = new ArrayList<>();
        for(String w : words){
            if (! list.contains(w)) {
                list.add(w);
            }
        }
        return list.size();
    }

    /**
     * Calculate (and return) the number of unique Strings in words
     * by creating a copy of words, sorting the copy, and looking for
     * runs of duplicate values
     * @param words is a list of strings
     * @return number of unique values in words
     */
    public static int sortUnique(ArrayList<String> words){
        ArrayList<String> list = new ArrayList<>(words);
        Collections.sort(list);
        int unique = 1;
        // invariant: unique is number of different values between 1 and k-1 (inclusive)
        for(int k=1; k < list.size(); k++){
            if (!list.get(k).equals(list.get(k-1))){
                unique += 1;
            }
        }
        return unique;
    }

    public static void timeAll(String filename) throws FileNotFoundException {
        ArrayList<String> words = readWords(filename);
        System.out.printf("read %d words\n",words.size());

        List<Function<ArrayList<String>,Integer>> funlist = List.of(
            UniqueTimingMethods::setUnique,
            UniqueTimingMethods::sortUnique,
            UniqueTimingMethods::listUnique
        );


        // call each xyzUnique method and for each one
        // call with a list of Strings that doubles in size, starting with
        // original list (read from a file)
        
        for(Function<ArrayList<String>,Integer> func : funlist){
            for(int k=1; k <= 32; k *= 2){
                ArrayList<String> copy = new ArrayList<>();
                for(int j=0; j < k; j++){
                    copy.addAll(words);
                }
                System.gc();
                double start = System.nanoTime();
                int result = func.apply(copy);
                double end = System.nanoTime();
                double time = (end-start)/1e9;
                System.out.printf("%-12d%-8d%1.3f\n",copy.size(),result,time);
            }
            System.out.println("-------------");
        }
    }
    public static void main(String[] args) throws FileNotFoundException {
        timeAll("data/kjv10.txt");
    }
}
